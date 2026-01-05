package excel.model.sheetscript.value;

import java.util.List;

import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.expression.Expression;

public class LambdaVal extends Value {
    private List<String> params;
    private Expression body;
    private Env env;

    public LambdaVal(List<String> params, Expression body, Env env) {
        this.params = params;
        this.body = body;
        this.env = env;
    }

    public List<String> getParams() {
        return params;
    }

    public Expression getBody() {
        return body;
    }

    public Env getEnv() {
        return env;
    }

    @Override
    public String toString() {
        return "LAMBDA";
    }
}
