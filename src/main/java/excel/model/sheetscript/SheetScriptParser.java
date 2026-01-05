package excel.model.sheetscript;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Predicate;

import excel.model.interpreteradrien.lexer.Token;
import excel.model.sheetscript.expression.*;
import excel.tools.ListUtils;

public class SheetScriptParser {

    private record ParserResult(Expression expression, List<Token> remainingTokens) {
    };

    // public Expression run(List<Token> tokens) {
    // return Optional
    // .ofNullable(parse(tokens))
    // .filter(res -> res.remainingTokens().isEmpty())
    // .map(res -> res.expression())
    // .orElseThrow(() -> new RuntimeException("Unexpected end of input"));
    // }

    public List<Expression> run(List<Token> tokens) {
        List<Expression> expressions = new ArrayList<>();
        List<Token> current = tokens;

        while (!current.isEmpty()) {
            ParserResult result = parse(current);
            expressions.add(result.expression());
            current = result.remainingTokens();
        }

        return expressions;
    }

    public ParserResult parse(List<Token> tokens) {
        return ListUtils
                .checkNotEmpty(tokens)
                .map(toks -> switch (toks.get(0).getType()) {
                    case LEFT_PAREN ->
                        parseExpression(skipFirst(toks));
                    case SYMBOL ->
                        parseVar(toks);
                    case NUMBER, STRING, BOOLEAN ->
                        parseTerminal(toks);
                    default ->
                        throw new RuntimeException(String.format("1 Unknown token '%s'", toks.get(0)));
                }).orElseThrow(() -> new RuntimeException("1 Unexpected end of input"));
    }

    private ParserResult parseExpression(List<Token> tokens) {
        return ListUtils
                .checkNotEmpty(tokens)
                .map(toks -> switch (toks.get(0).getType()) {
                    case IF ->
                        parseIf(skipFirst(toks));
                    case LET ->
                        parseLet(skipFirst(toks));
                    case DEFINE ->
                        parseDefine(skipFirst(toks));
                    case SYMBOL ->
                        parseApplication(toks);
                    case LAMBDA ->
                        parseLambda(skipFirst(toks));
                    default ->
                        throw new RuntimeException(String.format("2 Unknown token '%s'", toks.get(0)));
                })
                .orElseThrow(() -> new RuntimeException("2 Unexpected end of input"));
    }

    private ParserResult parseIf(List<Token> tokens) {
        ParserResult condition = parse(tokens);
        ParserResult consequent = parse(condition.remainingTokens());
        ParserResult alternative = null;

        List<Token> remainingTokens = consequent.remainingTokens();

        if (!firstTokenEqual(t -> t.isCloseSep(), remainingTokens)) {
            alternative = parse(remainingTokens);
            remainingTokens = alternative.remainingTokens();
        }

        List<Token> rest = consume(t -> t.isCloseSep(), remainingTokens);

        return new ParserResult(
                new IfExp(
                        condition.expression(),
                        consequent.expression(),
                        alternative != null ? alternative.expression() : null),
                rest);
    }

    private ParserResult parseTerminal(List<Token> tokens) {
        return switch (tokens.get(0).getType()) {
            case BOOLEAN ->
                new ParserResult(new BooleanExp(tokens.get(0).getValue()), skipFirst(tokens));
            case NUMBER ->
                new ParserResult(new NumberExp(tokens.get(0).getValue()), skipFirst(tokens));
            case STRING ->
                new ParserResult(new StringExp(tokens.get(0).getValue()), skipFirst(tokens));
            default -> throw new RuntimeException("Error");
        };
    }

    private ParserResult parseLet(List<Token> tokens) {

        List<Token> toks = consume(t -> t.isOpenParenthesis(), tokens);

        List<LetBinding> bindings = new ArrayList<>();

        while (!firstTokenEqual(t -> t.isCloseParenthesis(), toks)) {
            toks = consume(t -> t.isOpenSep(), toks);
            String name = toks.get(0).getValue();
            ParserResult res = parse(skipFirst(toks));
            LetBinding b = new LetBinding(name, res.expression());
            bindings.add(b);
            toks = consume(t -> t.isCloseSep(), res.remainingTokens());
        }

        toks = consume(t -> t.isCloseParenthesis(), toks);
        ParserResult res = parse(toks);

        return new ParserResult(new LetExp(bindings, res.expression()), skipFirst(res.remainingTokens()));
    }

    private ParserResult parseVar(List<Token> tokens) {
        return new ParserResult(new VarExp(tokens.get(0).getValue()), skipFirst(tokens));
    }

    private ParserResult parseDefine(List<Token> tokens) {
        String id = tokens.get(0).getValue();
        ParserResult res = parse(skipFirst(tokens));
        return new ParserResult(new DefineExp(id, res.expression()), skipFirst(res.remainingTokens()));
    }

    private ParserResult parseLambda(List<Token> tokens) {
        List<Token> toks = consume(t -> t.isOpenParenthesis(), tokens);
        List<String> params = new ArrayList<>();
        while (!firstTokenEqual(t -> t.isCloseParenthesis(), toks)) {
            String param = toks.get(0).getValue();
            params.add(param);
            toks = skipFirst(toks);
        }

        toks = consume(t -> t.isCloseParenthesis(), toks);
        ParserResult res = parse(toks);

        return new ParserResult(
                new LambdaExp(params, res.expression()), skipFirst(res.remainingTokens()));
    }

    private ParserResult parseApplication(List<Token> tokens) {
        ParserResult res = parseVar(tokens);
        Expression lambda = res.expression();
        List<Expression> args = new ArrayList<>();
        List<Token> toks = res.remainingTokens();

        while (!firstTokenEqual(t -> t.isCloseParenthesis(), toks)) {
            res = parse(toks);
            args.add(res.expression());
            toks = res.remainingTokens();
        }

        return new ParserResult(new ApplicationExp(lambda, args), skipFirst(toks));
    }

    private List<Token> consume(Predicate<Token> pred, List<Token> tokens) {
        return ListUtils
                .checkNotEmpty(tokens)
                .filter(toks -> pred.test(ListUtils.first(toks)))
                .map(toks -> skipFirst(toks))
                .orElseThrow(() -> new RuntimeException("Unexpected end of input"));
    }

    private boolean firstTokenEqual(Predicate<Token> pred, List<Token> tokens) {
        return ListUtils
                .checkNotEmpty(tokens)
                .map(t -> pred.test(t.get(0)))
                .orElseThrow(() -> new RuntimeException("Unexpected end of input"));

    }

    private List<Token> skipFirst(List<Token> tokens) {
        return ListUtils.skipFirst(tokens);
    }

}
