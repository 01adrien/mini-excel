package excel.model.sheetscript.expression;

import java.util.ArrayList;
import java.util.List;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.value.LambdaVal;
import excel.model.sheetscript.value.Value;

public class LambdaExp extends Expression {

    private List<String> params = new ArrayList<>();
    private Expression body;

    public LambdaExp(List<String> params, Expression body) {
        this.params = params;
        this.body = body;
    }

    @Override
    public Value interpret(Env env) {
        return new LambdaVal(params, body, env);
    }

    @Override
    public String toString() {
        return "(lambda ("
                .concat(params
                        .stream()
                        .reduce("", (acc, curr) -> acc + " " + curr))
                .concat(")")
                .concat(body.toString())
                .concat(")");
    }

}
