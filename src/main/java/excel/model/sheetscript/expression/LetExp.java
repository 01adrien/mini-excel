package excel.model.sheetscript.expression;

import java.util.List;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.env.EnvBinding;
import excel.model.sheetscript.value.Value;

public class LetExp extends Expression {

    private final List<LetBinding> bindings;
    private final Expression exp;

    public LetExp(List<LetBinding> bindings, Expression exp) {
        this.bindings = bindings;
        this.exp = exp;
    }

    @Override
    public String toString() {
        return "(let ("
                .concat(bindings
                        .stream()
                        .map(LetBinding::toString)
                        .reduce("", (acc, curr) -> acc + curr))
                .concat(")")
                .concat(exp.toString());
    }

    @Override
    public Value interpret(Env env) {
        List<EnvBinding> newBindings = bindings
                .stream()
                .map((b) -> new EnvBinding(b.id(), b.exp().interpret(env)))
                .toList();
        return exp.interpret(env.extend(new Env(newBindings)));
    }

}