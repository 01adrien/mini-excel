package excel.model.sheetscript.expression;

import java.util.List;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.env.EnvBinding;
import excel.model.sheetscript.value.LambdaVal;
import excel.model.sheetscript.value.Value;
import excel.tools.ListUtils;

public class ApplicationExp extends Expression {

    private Expression lambda;
    private List<Expression> args;

    public ApplicationExp(Expression lambda, List<Expression> args) {
        this.args = args;
        this.lambda = lambda;
    }

    @Override
    public Value interpret(Env env) {
        LambdaVal lambda = (LambdaVal) this.lambda.interpret(env);
        List<EnvBinding> bindings = ListUtils.zip(
                lambda.getParams(), args, (param, arg) -> new EnvBinding(param, arg.interpret(env)));
        Env e = lambda.getEnv().extend(new Env(bindings));
        Value v = lambda.getBody().interpret(e);
        // System.out.println();
        return v;
    }

    @Override
    public String toString() {
        return "("
                .concat(lambda.toString())
                .concat(args
                        .stream()
                        .map(Object::toString)
                        .reduce("", (acc, curr) -> acc + " " + curr))
                .concat(")");
    }

}
