package excel.model.interpreteradrien.lexer;

import java.util.List;
import java.util.Scanner;
import java.util.regex.MatchResult;
import java.util.regex.Pattern;

import excel.exceptions.SyntaxErrorException;

public class Lexer {

    private final List<TokenRule> rules;

    private final Pattern pattern;

    public Lexer(List<TokenRule> rules, Pattern pattern) {
        this.rules = rules;
        this.pattern = pattern;
    }

    @SuppressWarnings("resource")
    public List<Token> tokenize(String input) {
        return new Scanner(input)
                .findAll(pattern)
                .map(MatchResult::group)
                .map(str -> rules.stream()
                        .filter(r -> r.match(str))
                        .findFirst()
                        .map(r -> new Token(r.getType(), str))
                        .orElseThrow(SyntaxErrorException::new))
                .toList();
    }

}