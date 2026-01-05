package excel.model.sheetscript;

import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.expression.Expression;
import excel.model.sheetscript.value.Value;

public class Test {
    public static void main(String[] args) {
        Lexer lexer = new SheetScriptLexerBuilder().build();
        SheetScriptParser parser = new SheetScriptParser();

        Env env = new StdLib().load();

        String src = """
                (define FACT
                    (lambda (n)
                      (if (eq n 0)
                          1
                          (* n (FACT (- n 1))))))
                                                  """;
        // String src2 = "(+ (- 5 1) (- 5 2))";
        // Expression exp1 = parser.run(lexer.tokenize(src));
        // exp1.interpret(env);

        // env.print();

        // Expression exp2 = parser.run(lexer.tokenize("(+ 5 true)"));

        // System.out.println(exp2.getClass());
        // Value val = exp2.interpret(env);

        // System.out.println(val);

    }

}
