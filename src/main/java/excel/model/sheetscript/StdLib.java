package excel.model.sheetscript;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.interpreteradrien.lexer.Token;
import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.env.EnvBinding;
import excel.model.sheetscript.expression.BinaryExp;
import excel.model.sheetscript.expression.Expression;
import excel.model.sheetscript.expression.LambdaExp;
import excel.model.sheetscript.expression.UnaryExp;
import excel.model.sheetscript.expression.VarExp;

public class StdLib {
        public Env load() {

                // Fonctions primitives definis par les expressions du langages

                List<EnvBinding> functions = new ArrayList<>();

                functions.add(binaryFunction("+", "+"));
                functions.add(binaryFunction("-", "-"));
                functions.add(binaryFunction("*", "*"));
                functions.add(binaryFunction("/", "/"));

                functions.add(binaryFunction("<", "<"));
                functions.add(binaryFunction(">", ">"));
                functions.add(binaryFunction("<=", "<="));
                functions.add(binaryFunction(">=", ">="));
                functions.add(binaryFunction("eq", "eq"));
                functions.add(binaryFunction("mod", "mod"));

                functions.add(binaryFunction("and", "and"));
                functions.add(binaryFunction("or", "or"));
                functions.add(unaryFunction("not", "not"));
                functions.add(unaryFunction("neg", "neg"));

                Env env = new Env(functions);
                // env.loadSheetScriptFile("src/main/java/excel/model/sheetscript/lib.ss");

                return env;

        }

        private EnvBinding binaryFunction(String name, String op) {
                return new EnvBinding(name, new LambdaExp(
                                Arrays.asList("a", "b"),
                                new BinaryExp(op, new VarExp("a"), new VarExp("b")))
                                .interpret(new Env(null)));
        }

        private EnvBinding unaryFunction(String name, String op) {
                return new EnvBinding(name, new LambdaExp(
                                Arrays.asList("x"),
                                new UnaryExp(op, new VarExp("x")))
                                .interpret(new Env(null)));
        }

}
