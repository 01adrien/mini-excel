package excel.model.interpreteradrien.expression;

import static excel.tools.ExcelConverter.excelToRowCol;

import java.util.HashSet;
import java.util.Objects;

import excel.exceptions.CircularRefErrorException;
import excel.exceptions.ErrorMsg;
import excel.exceptions.EvaluationErrorException;
import excel.model.SpreadsheetCellModel;
import excel.model.SpreadsheetModel;
import excel.model.interpreteradrien.value.Value;

public class CellRefExp extends ExpressionAdrien {

    private final SpreadsheetCellModel ref;
    private final SpreadsheetCellModel cell;
    private final String cellName;

    public CellRefExp(String cellName, SpreadsheetCellModel cell, SpreadsheetModel sheet) {

        this.cellName = cellName.toUpperCase();
        if (sheet.isOutBoundCell(this.cellName)) {
            throw new EvaluationErrorException();
        }
        int[] rowCol = excelToRowCol(this.cellName);
        int row = rowCol[0];
        int col = rowCol[1];
        this.cell = cell;
        this.ref = sheet.getCell(row, col);

        ref.getValueProperty().addListener((observableValue, oldVal, newVal) -> {
            if (!Objects.equals(oldVal, newVal)) {
                if (newVal != null && newVal.equals(ErrorMsg.SYNTAX.toString())) {
                    cell.getExpAdrien().setError(true);
                }
                cell.reevaluate();
            }
        });

    }

    public String getCellRefName() {
        return ref.getName();
    }

    @Override
    public Value interpret() {
        if (ref.getExpAdrien() == null || ref.getExpAdrien().isError) {
            throw new EvaluationErrorException();
        }
        HashSet<String> visited = new HashSet<>();
        if (this.hasCycle(cell.getName(), visited)) {
            throw new CircularRefErrorException();
        }
        return ref.getExpAdrien().interpret();
    }

    @Override
    public boolean hasCycle(String cell, HashSet<String> visited) {
        if (visited.contains(ref.getName())) {
            return true;
        }
        if (ref.getExpAdrien() == null) {
            throw new EvaluationErrorException(); // empty cell ref to an empty cell
        }
        visited.add(this.cellName);
        boolean cycle = ref.getExpAdrien().hasCycle(cell, visited);
        if (cycle) {
            return true;
        }
        visited.remove(this.cellName);
        return false;
    }

    @Override
    public String toString() {
        return cellName;
    }

    @Override
    public void setError(boolean b) {
        // handle set error when cycle to update error msg
        isError = b;
        if (ref.getExpAdrien() != null && !ref.getExpAdrien().isError) {
            ref.getExpAdrien().setError(b);
        }
    }

    @Override
    public ExpressionType getType() {
        return ExpressionType.CELL_REF;
    }

    @Override
    public ExpressionType checkSyntax() {
        return getType();
    }

    @Override
    public boolean isTerminal() {
        return false;
    }

}
