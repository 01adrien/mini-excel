package excel.model.interpreteradrien.expression.function;

import java.util.List;

import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.model.interpreteradrien.value.Value;

@FunctionalInterface
public interface ExcelFunction {
    Value call(List<ExpressionAdrien> args);
}
