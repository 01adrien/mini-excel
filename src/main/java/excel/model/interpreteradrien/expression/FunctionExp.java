package excel.model.interpreteradrien.expression;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;

import excel.exceptions.CircularRefErrorException;
import excel.exceptions.EvaluationErrorException;
import excel.model.SpreadsheetCellModel;
import excel.model.SpreadsheetModel;
import excel.model.interpreteradrien.expression.function.ExcelFunction;
import excel.model.interpreteradrien.expression.function.ExcelLib;
import excel.model.interpreteradrien.value.Value;
import excel.model.interpreteradrien.value.ValueType;
import excel.tools.ExcelConverter;

public class FunctionExp extends ExpressionAdrien {

    private SpreadsheetModel sheet;

    private List<ExpressionAdrien> args;

    private SpreadsheetCellModel cell;

    private String name;

    public FunctionExp(
            String name, List<ExpressionAdrien> args,
            SpreadsheetCellModel cell, SpreadsheetModel sheet) {
        this.sheet = sheet;
        this.cell = cell;
        this.name = name;
        this.args = args;
    }

    private static final Map<String, ExcelFunction> functions = new HashMap<>() {
        {
            put("SUM", ExcelLib.sum());
            put("AVERAGE", ExcelLib.average());
            put("MAX", ExcelLib.max());
            put("MIN", ExcelLib.min());
            put("PRODUCT", ExcelLib.product());
            put("IS_NUMBER", ExcelLib.isNumber());
            put("ABS", ExcelLib.abs());
            put("SQRT", ExcelLib.sqrt());
            put("LEN", ExcelLib.len());
            put("UPPER", ExcelLib.upper());
            put("LOWER", ExcelLib.lower());
            put("COND", ExcelLib.cond());
            put("TYPE", ExcelLib.type());
        }
    };

    @Override
    public Value interpret() {
        if (anyError()) {
            throw new EvaluationErrorException();
        }

        if (hasCycle(cell.getName(), new HashSet<>())) {
            throw new CircularRefErrorException();
        }

        return functions.getOrDefault(name, (args) -> {
            if (sheet.getEnv().isPresent(name)) {
                return executeSheetScriptFunction(name, args).interpret();
            }
            throw new EvaluationErrorException();
        }).call(args);
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        return getFunctionCells()
                .stream()
                .anyMatch(c -> c.getName().equals(cell)
                        || c.getExpAdrien().hasCycle(c.getName(), new HashSet<>()));
    }

    @Override
    public ExpressionType checkSyntax() {
        return getType();
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.CELL_REF;
    }

    @Override
    public void setError(boolean b) {
        isError = args.stream().anyMatch((e) -> e.isError);
    }

    @Override
    public boolean isTerminal() {
        return true;
    }

    private List<SpreadsheetCellModel> getFunctionCells() {
        return args
                .stream()
                .filter(CellRefExp.class::isInstance)
                .map(CellRefExp.class::cast)
                .map(e -> {
                    int[] pos = ExcelConverter.excelToRowCol(e.getCellRefName());
                    return sheet.getCell(pos[0], pos[1]);

                }).toList();

    }

    private boolean anyError() {
        return isError || getFunctionCells()
                .stream()
                .anyMatch(c -> c.getExpAdrien() == null ||
                        c.getExpAdrien().isError);
    }

    private ExpressionAdrien executeSheetScriptFunction(String name, List<ExpressionAdrien> args) {
        return ExpressionAdrien.tryFrom(
                sheet.executeSheetScriptFunction(
                        name,
                        args.stream()
                                .map(ExpressionAdrien::interpret)
                                .map((v) -> v.getType().equals(ValueType.STRING)
                                        ? "\"".concat(v.toString()).concat("\"")
                                        : v.toString())
                                .toList()));

    }

}
