package excel.model;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import static excel.tools.ExcelConverter.excelToRowCol;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;

import excel.exceptions.EvaluationErrorException;
import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.sheetscript.SheetScriptLexerBuilder;
import excel.model.sheetscript.SheetScriptParser;
import excel.model.sheetscript.StdLib;
import excel.model.sheetscript.env.Env;
import excel.model.sheetscript.expression.Expression;
import excel.tools.ExcelConverter;

public class SpreadsheetModel {
    private final int rows;
    private final int columns;
    private final ObservableList<ObservableList<SpreadsheetCellModel>> data = FXCollections.observableArrayList();
    private final SimpleStringProperty inputText = new SimpleStringProperty("");
    private String currentInterpreter;

    private Env env = new StdLib().load();

    public SpreadsheetModel(int rows, int columns) {
        this.rows = rows;
        this.columns = columns;
        currentInterpreter = "ADRIEN";
        // currentInterpreter = "FRANCISCO";
        IntStream.range(0, rows).forEach(a -> addNewRow());
    }

    private void addNewRow() {
        ObservableList<SpreadsheetCellModel> newRow = FXCollections.observableArrayList();
        for (int column = 0; column < columns; column++) {
            newRow.add(new SpreadsheetCellModel("", data.size(), column, this));
        }
        data.add(newRow);
    }

    public int getRowCount() {
        return rows;
    }

    public int getColumnCount() {
        return columns;
    }

    public SpreadsheetCellModel getCell(int line, int column) {
        return data.get(line).get(column);
    }

    public SimpleStringProperty getInputValueProperty() {
        return inputText;
    }

    public void setInputText(String txt) {
        inputText.set(txt);
    }

    public void setCurrentInterpreter(String name) {
        currentInterpreter = name;
    }

    public String getCurrentInterpreter() {
        return currentInterpreter;
    }

    public boolean isOutBoundCell(String cellName) {
        int[] rowCol = excelToRowCol(cellName);
        int row = rowCol[0];
        int col = rowCol[1];
        return row >= this.rows || col >= this.columns;
    }

    public boolean isOutBoundRange(String first, String last) {
        return isOutBoundCell(first) || isOutBoundCell(last);
    }

    public List<SpreadsheetCellModel> getCellsFromRange(String first, String last) {
        if (isOutBoundRange(first, last)) {
            throw new EvaluationErrorException();
        }
        List<SpreadsheetCellModel> cells = new ArrayList<>();

        int[] firstIndices = ExcelConverter.excelToRowCol(first);
        int[] lastIndices = ExcelConverter.excelToRowCol(last);

        int startColumn = Math.min(firstIndices[0], lastIndices[0]);
        int endColumn = Math.max(firstIndices[0], lastIndices[0]);
        int startRow = Math.min(firstIndices[1], lastIndices[1]);
        int endRow = Math.max(firstIndices[1], lastIndices[1]);

        for (int col = startColumn; col <= endColumn; col++) {
            for (int row = startRow; row <= endRow; row++) {
                cells.add(getCell(col, row));
            }
        }

        return cells;
    }

    public String executeSheetScriptFunction(String id, List<String> args) {
        SheetScriptParser parser = new SheetScriptParser();
        Lexer lexer = new SheetScriptLexerBuilder().build();
        String src = "(" + id + " " + String.join(" ", args) + ")";
        List<Expression> exp = parser.run(lexer.tokenize(src));
        return exp.get(0).interpret(env).toString();
    }

    public Env getEnv() {
        return env;
    }

}
