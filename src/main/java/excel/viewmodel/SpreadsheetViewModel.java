package excel.viewmodel;

import excel.model.SpreadsheetModel;
import excel.model.sheetscript.env.Env;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.SimpleBooleanProperty;
import javafx.beans.property.SimpleStringProperty;

import java.util.ArrayList;
import java.util.List;

public class SpreadsheetViewModel {
    private final int NB_ROW, NB_COL;
    private final List<SpreadsheetCellViewModel> cellVMs = new ArrayList<>(); // Liste des VM associés aux cellules
    private final SpreadsheetModel model;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private final BooleanProperty cellIsSelected = new SimpleBooleanProperty(false);
    private final Commander cmd = new Commander(this);

    public SpreadsheetViewModel(SpreadsheetModel model) {
        this.NB_ROW = model.getRowCount();
        this.NB_COL = model.getColumnCount();
        for (int i = 0; i < NB_ROW; i++) {
            for (int j = 0; j < NB_COL; j++) {
                cellVMs.add(new SpreadsheetCellViewModel(model.getCell(i, j), cmd));
            }
        }
        this.model = model;

    }

    public SpreadsheetCellViewModel getCellViewModel(int line, int column) {
        return cellVMs.get(line * NB_COL + column);
    }

    public int getRowCount() {
        return model.getRowCount();
    }

    public int getColumnCount() {
        return model.getColumnCount();
    }

    public void setCellValue(int line, int column, String value) {
        getCellViewModel(line, column).setCellValue(value);
    }

    public String getCellFormula(int row, int col) {
        return getCellViewModel(row, col).getFormula();
    }

    @SuppressWarnings("exports")
    public SimpleStringProperty getInputValueProperty() {
        return model.getInputValueProperty();
    }

    public void setInputText(String txt) {
        model.setInputText(txt);
    }

    public void setSelectedRow(int row) {
        selectedRow = row;
    }

    public void setSelectedCol(int col) {
        selectedCol = col;
    }

    public int getSelectedRow() {
        return selectedRow;
    }

    public int getSelectedCol() {
        return selectedCol;
    }

    public void setCurrentInterpreter(String name) {
        model.setCurrentInterpreter(name);
    }

    public String getCurrentInterpreter() {
        return model.getCurrentInterpreter();
    }

    public BooleanProperty cellIsSelectedProperty() {
        return cellIsSelected;
    }

    public void setCellIsSelected(boolean selected) {
        cellIsSelected.set(selected);
    }

    public void undo() {
        cmd.undo();
    }

    public void redo() {
        cmd.redo();
    }

    public Env getEnv() {
        return model.getEnv();
    }

}
