package excel.model;

import java.util.Set;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

import excel.exceptions.CircularRefErrorException;
import excel.exceptions.EvaluationErrorException;
import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.Interpreter;
import excel.model.interpreteradrien.expression.ExpressionAdrien;
import excel.tools.ExcelConverter;
import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;

import static excel.tools.ExcelConverter.excelToRowCol;

public class SpreadsheetCellModel {
    private final SimpleObjectProperty<String> valueProperty = new SimpleObjectProperty<>("O");
    private final SpreadsheetModel sheetModel;
    public String formula;
    private final Set<SpreadsheetCellModel> cellRefs = new HashSet<>();
    private final String cellName; // A1, F8...
    private ExpressionAdrien expAdrien;
    private Interpreter interpreterAdrien;
    private final Map<String, Function<String, String>> interpreters = Map.of(
            "ADRIEN", this::interpretAdrien);

    public SpreadsheetCellModel(String value, int row, int column, SpreadsheetModel sheetModel) {
        this.valueProperty.set(value);
        this.sheetModel = sheetModel;
        this.interpreterAdrien = new Interpreter(sheetModel, this);
        this.cellName = ExcelConverter.rowColToExcel(row, column);
    }

    public ReadOnlyObjectProperty<String> valueProperty() {
        return this.valueProperty;
    }

    public void set(String value) {
        System.out.println("INTERPRETED BY " + sheetModel.getCurrentInterpreter());
        this.formula = value.replaceAll("\"", "");
        resetRefs();
        if (value != null && value.startsWith("=")) {
            try {
                this.valueProperty.set(interpreters.get(sheetModel.getCurrentInterpreter()).apply(value));
            } catch (SyntaxErrorException | EvaluationErrorException | CircularRefErrorException e) {
                this.valueProperty.set(e.getMessage());

            }
        } else {
            this.expAdrien = ExpressionAdrien.tryFrom(value);
            this.valueProperty.set(expAdrien.interpret().toString());
        }
    }

    public String interpretAdrien(String value) throws SyntaxErrorException {
        expAdrien = interpreterAdrien.makeExp(value.substring(1));
        expAdrien.checkSyntax();
        return expAdrien.interpret().toString();
    }

    public ExpressionAdrien getExpAdrien() {
        return expAdrien;
    }

    public SpreadsheetCellModel getCell(int line, int column) {
        return sheetModel.getCell(line, column);
    }

    public String getName() {
        return cellName;
    }

    public SimpleObjectProperty<String> getValueProperty() {
        return this.valueProperty;
    }

    public void reevaluate() {
        this.set(this.formula);
    }

    public String getFormula() {
        return formula;
    }

    public boolean isCircularRef(SpreadsheetCellModel cellModel) {
        return cellRefs.contains(cellModel);
    }

    public void addAllRefsFrom(SpreadsheetCellModel otherCellModel) {
        cellRefs.add(otherCellModel);
        cellRefs.addAll(otherCellModel.getRefs());
    }

    public Set<SpreadsheetCellModel> getRefs() {
        return cellRefs;
    }

    public void resetRefs() {
        cellRefs.clear();
    }

    public String getStringValueFromOtherCell(String reference) {

        int[] rowCol = excelToRowCol(reference.toUpperCase());
        int row = rowCol[0];
        int col = rowCol[1];

        if ((row < 0 || col < 0) || (row >= sheetModel.getRowCount() || col >= sheetModel.getColumnCount())) {
            throw new EvaluationErrorException();
        }

        SpreadsheetCellModel otherCell = this.getCell(row, col);
        this.addAllRefsFrom(otherCell);

        otherCell.getValueProperty().addListener((observableValue, oldVal, newVal) -> {
            if (!Objects.equals(oldVal, newVal)) {
                this.reevaluate();
            }
        });

        // if (otherCell == null || otherCell.getValueProperty().get().isEmpty()) {
        // throw new EvaluationErrorException();
        // }

        if (otherCell.isCircularRef(this)) {
            throw new CircularRefErrorException();
        }

        return otherCell.getValueProperty().getValue();
    }
}
