package excel.model.sheetscript.env;

import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.interpreteradrien.lexer.Token;
import excel.model.sheetscript.SheetScriptLexerBuilder;
import excel.model.sheetscript.SheetScriptParser;
import excel.model.sheetscript.expression.Expression;
import excel.model.sheetscript.value.Value;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.HashMap;
import java.util.List;

public class Env {

    private HashMap<String, Value> env = new HashMap<>();

    public Env(List<EnvBinding> bindings) {
        if (bindings != null) {
            bindings.stream().forEach((b) -> env.put(b.id(), b.val()));
        }
    }

    public Value lookup(String name) {

        if (!env.containsKey(name)) {
            throw new RuntimeException("Unboud symbol : " + name);
        }
        return env.get(name);
    }

    public boolean isPresent(String id) {
        return env.containsKey(id);
    }

    public void define(String id, Value value) {
        env.put(id, value);
    }

    public Env extend(Env newEnv) {
        env.putAll(newEnv.env);
        return this;
    }

    public void print() {
        env.forEach((k, v) -> System.out.println(k + " " + v));
    }

    public void loadSheetScriptFile(String path) {
        SheetScriptParser parser = new SheetScriptParser();
        Lexer lexer = new SheetScriptLexerBuilder().build();
        File file = new File(path);

        try {
            String content = new String(Files.readAllBytes(file.toPath()), StandardCharsets.UTF_8);

            List<Token> tokens = lexer.tokenize(content);

            List<Expression> exps = parser.run(tokens); // run doit retourner une List<Expression>

            for (Expression exp : exps) {
                exp.interpret(this);
            }
        } catch (IOException e) {
            throw new RuntimeException("Erreur lors de la lecture du fichier : " + path, e);
        }
    }

    @Override
    public String toString() {
        return String.join("\n", env.keySet());
    }

}

// public class Env {

// private final HashMap<String, Value> env = new HashMap<>();
// private final Env parent;

// // Constructeur pour l'environnement racine (sans parent)
// public Env() {
// this.parent = null;
// }

// // Constructeur avec bindings + parent (utilisé pour extend)
// public Env(List<EnvBinding> bindings, Env parent) {
// this.parent = parent;
// if (bindings != null) {
// for (EnvBinding b : bindings) {
// // ⚠️ Évaluer les expressions dans l'env parent (pas this)
// env.put(b.id(), b.val());
// }
// }
// }

// public Value lookup(String name) {
// print();
// System.out.println("---------------------------------");
// if (env.containsKey(name)) {
// return env.get(name);
// } else if (parent != null) {
// return parent.lookup(name);
// } else {
// throw new RuntimeException("Unbound symbol : " + name);
// }
// }

// public void define(String id, Value value) {
// env.put(id, value);
// }

// public boolean isPresent(String id) {
// return env.containsKey(id) || (parent != null && parent.isPresent(id));
// }

// public Env extend(List<EnvBinding> bindings) {
// return new Env(bindings, this);
// }

// public void print() {
// System.out.println("---- Env ----");
// env.forEach((k, v) -> System.out.println(k + " = " + v));
// if (parent != null) {
// parent.print();
// }
// }
// }
