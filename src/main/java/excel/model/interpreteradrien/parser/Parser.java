package excel.model.interpreteradrien.parser;

import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.expression.CellRefExp;
import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.lexer.Token;
import excel.tools.ListUtils;

import excel.model.SpreadsheetCellModel;
import excel.model.SpreadsheetModel;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import java.util.function.Predicate;

public class Parser {

    private SpreadsheetModel sheet;
    private SpreadsheetCellModel cell;

    private record ParserResult(
            ExpressionBuilder builder, List<Token> remainingTokens) {
    }

    private record ArgsParserResult(List<ExpressionAdrien> args, List<Token> remainingTokens) {
    }

    public Parser(SpreadsheetModel sheet, SpreadsheetCellModel cell) {
        this.sheet = sheet;
        this.cell = cell;

    }

    public ExpressionAdrien parse(List<Token> tokens) {
        return Optional
                .of(parseLogicalExp(tokens))
                .filter(res -> res.remainingTokens().isEmpty())
                .map(res -> res.builder().getExpression())
                .orElseThrow(SyntaxErrorException::new);
    }

    ParserResult parseLogicalExp(List<Token> tokens) {
        return parseRule(tokens, Token::isOr, this::parseLogicalTerm);
    }

    ParserResult parseLogicalTerm(List<Token> tokens) {
        return parseRule(tokens, Token::isAnd, this::parseComparisonExp);
    }

    ParserResult parseComparisonExp(List<Token> tokens) {
        return parseRule(tokens, Token::isComparison, this::parseArithmeticExp);
    }

    ParserResult parseArithmeticExp(List<Token> tokens) {
        return parseRule(tokens, Token::isAdditive, this::parseArithmeticTerm);
    }

    ParserResult parseArithmeticTerm(List<Token> tokens) {
        return parseRule(tokens, Token::isMultiplicative, this::parseFactor);
    }

    private ParserResult parseRule(
            List<Token> tokens,
            Predicate<Token> checkPrecedence,
            Function<List<Token>, ParserResult> nextRule) {

        ParserResult initial = nextRule.apply(tokens);

        return tokens
                .stream()
                .reduce(initial, (acc, token) -> Optional
                        .of(acc)
                        .filter(res -> res.remainingTokens().stream().findFirst()
                                .map(t -> checkPrecedence.test(t))
                                .orElse(false))
                        .map(res -> {
                            String op = res.remainingTokens().get(0).getValue();
                            ParserResult next = nextRule.apply(skipFirst(res.remainingTokens()));
                            return new ParserResult(
                                    res.builder().binaryOp(op, next.builder().getExpression()),
                                    next.remainingTokens());
                        })
                        .orElse(acc), (res1, res2) -> res2);
    }

    private ParserResult parseFactor(List<Token> tokens) {
        return Optional
                .of(tokens)
                .filter(ListUtils::notEmpty)
                .map(ListUtils::first)
                .map(token -> token.isUnary()
                        ? parseUnary(tokens)
                        : token.isOpenParenthesis()
                                ? parseGrouping(tokens)
                                : token.isId()
                                        ? parseId(tokens)
                                        : parseTerminal(tokens))
                .orElseThrow(SyntaxErrorException::new);
    }

    private ParserResult parseUnary(List<Token> tokens) {

        Token token = ListUtils.first(tokens);
        Function<List<Token>, ParserResult> nextFunc = token.isUnaryNot()
                ? this::parseComparisonExp
                : this::parseFactor;

        ParserResult res = nextFunc.apply(skipFirst(tokens));

        return new ParserResult(
                res.builder().unaryOp(token.getValue()),
                res.remainingTokens());
    }

    private ParserResult parseGrouping(List<Token> tokens) {
        return Optional
                .of(parseLogicalExp(skipFirst(tokens)))
                .filter(r -> first(r.remainingTokens()).isCloseParenthesis())
                .map(p -> new ParserResult(p.builder(), skipFirst(p.remainingTokens())))
                .orElseThrow(SyntaxErrorException::new);
    }

    private ParserResult parseTerminal(List<Token> tokens) {
        Token token = ListUtils.first(tokens);
        return new ParserResult(
                new ExpressionBuilder().terminal(token, cell, sheet),
                skipFirst(tokens));
    }

    private ParserResult parseId(List<Token> tokens) {

        String id = ListUtils.first(tokens).getValue();

        ArgsParserResult res = getFunctionArgs(skipFirst(tokens));

        return new ParserResult(
                new ExpressionBuilder().function(id, res.args(), cell, sheet),
                res.remainingTokens());
    }

    private ArgsParserResult getFunctionArgs(List<Token> tokens) {
        return Optional
                .ofNullable(tokens)
                .filter(ts -> first(ts).isOpenParenthesis())
                .map(this::skipFirst)
                .filter(ts -> !first(ts).isCloseParenthesis())
                .map(ts -> parseArguments(new ArrayList<>(), ts))
                .filter(res -> first(res.remainingTokens).isCloseParenthesis())
                .map(res -> new ArgsParserResult(res.args(), skipFirst(res.remainingTokens())))
                .orElseThrow(SyntaxErrorException::new);
    }

    private ArgsParserResult parseArguments(List<ExpressionAdrien> acc, List<Token> tokens) {
        if (first(tokens).isCloseParenthesis()) {
            return new ArgsParserResult(acc, tokens);
        }

        ParserResult res = parseLogicalExp(tokens);
        ExpressionAdrien expr = res.builder().getExpression();
        List<Token> rest = res.remainingTokens();

        List<ExpressionAdrien> updatedAcc = new ArrayList<>(acc);
        updatedAcc.add(expr);

        if (!first(rest).isSeparator()) {
            return new ArgsParserResult(updatedAcc, rest);
        }

        String separator = first(rest).getValue();
        List<Token> nextTokens = skipFirst(rest);

        return switch (separator) {
            case "," -> handleComaSeparator(updatedAcc, nextTokens);
            case ":" -> handleRangeSeparator(updatedAcc, nextTokens);
            default -> throw new SyntaxErrorException();
        };
    }

    private ArgsParserResult handleComaSeparator(List<ExpressionAdrien> args, List<Token> rest) {
        return Optional
                .of(rest)
                .filter(ts -> !first(ts).isCloseParenthesis())
                .map(ts -> parseArguments(args, ts))
                .orElseThrow(SyntaxErrorException::new);
    }

    private ArgsParserResult handleRangeSeparator(List<ExpressionAdrien> args, List<Token> rest) {

        if (args.size() > 1) {
            throw new SyntaxErrorException();
        }

        ParserResult res = parseLogicalExp(rest);

        CellRefExp start = assertCellRef(ListUtils.first(args));
        CellRefExp end = assertCellRef(res.builder().getExpression());

        return new ArgsParserResult(
                getExpressionsFromRange(start.getCellRefName(), end.getCellRefName()),
                res.remainingTokens());
    }

    private List<Token> skipFirst(List<Token> tokens) {
        return ListUtils.skipFirst(tokens);
    }

    private Token first(List<Token> tokens) {
        return Optional
                .ofNullable(tokens)
                .filter(ListUtils::notEmpty)
                .map(ListUtils::first)
                .orElseThrow(SyntaxErrorException::new);
    }

    private List<ExpressionAdrien> getExpressionsFromRange(String first, String last) {
        return sheet
                .getCellsFromRange(first, last)
                .stream()
                .map(c -> new CellRefExp(c.getName(), cell, sheet))
                .map(ExpressionAdrien.class::cast)
                .toList();
    }

    private CellRefExp assertCellRef(ExpressionAdrien expr) {
        return Optional
                .of(expr)
                .filter(CellRefExp.class::isInstance)
                .map(CellRefExp.class::cast)
                .orElseThrow(SyntaxErrorException::new);
    }

}
