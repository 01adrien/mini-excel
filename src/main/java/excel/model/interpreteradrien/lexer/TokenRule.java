package excel.model.interpreteradrien.lexer;

import java.util.function.Predicate;

public class TokenRule {

    private final TokenType type;
    private final Predicate<String> rule;
    private final RegexGroup group;
    private final String regex;

    public TokenRule(TokenType type, String regex, RegexGroup group) {
        this.group = group;
        this.type = type;
        this.rule = (s) -> s.matches(regex);
        this.regex = regex;
    }

    public TokenType getType() {
        return type;
    }

    public boolean match(String str) {
        return rule.test(str);
    }

    public RegexGroup getGroup() {
        return group;
    }

    public String getRegex() {
        return regex;
    }
}
