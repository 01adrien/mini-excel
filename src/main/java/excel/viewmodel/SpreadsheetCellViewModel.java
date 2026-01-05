package excel.viewmodel;

import excel.model.SpreadsheetCellModel;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.ReadOnlyObjectProperty;

import java.text.DecimalFormat;

public class SpreadsheetCellViewModel {
    private boolean editMode = false;
    private final SpreadsheetCellModel model;
    private ObjectProperty<Object> cellContentProperty;
    public String visualContent;
    private final Commander cmd;

    public SpreadsheetCellViewModel(SpreadsheetCellModel model, Commander cmd) {
        this.model = model;
        this.cmd = cmd;
    }

    public boolean inEditMode() {
        return this.editMode;
    }

    public void insertFormula() {
        String formula = getFormula();
        if (formula != null) {
            editMode = true;
            cellContentProperty.set(getFormula());
            editMode = false;
        }
    }

    public String getVisualContent() {
        return visualContent;
    }

    public ReadOnlyObjectProperty<String> getCellValueProperty() {
        return model.valueProperty();
    }

    public void setCellValue(String value) {
        // ok if : no editMode and first time in this cell or newVal isn't the same as
        // current
        if (!inEditMode() && (getVisualContent() == null || !getVisualContent().equals(value))) {
            model.set(value);
        }
    }

    public String getFormula() {
        return model.getFormula();
    }

    public void setCellContentProperty(ObjectProperty<Object> cellContentProperty) {
        // Référence au contenu de la cellule visuelle (itemProperty de SpreadsheetCell)
        this.cellContentProperty = cellContentProperty;
    }

    public void setContent() {
        // get cellModel content
        String cellModelContent = model.getValueProperty().getValue();
        // format to display
        if (cellModelContent != null && cellModelContent.matches("-?\\d+([.,]\\d+)?")) {
            DecimalFormat df = new DecimalFormat("#.##");
            cellModelContent = df.format(Double.parseDouble(cellModelContent.replaceAll(",", ".")));
            cellModelContent = cellModelContent.replace(".", ",");
        }
        // save the visual content
        visualContent = cellModelContent;
        // set value on cell
        cellContentProperty.set(cellModelContent);
    }

    public void reinsertValue() {
        // reset the value of the previously selected cell,
        // it could reset every time, but I condition it to when no change happened
        // because the change listener triggers every time there is change
        if (getFormula() != null && getFormula().equals(cellContentProperty.getValue())) {
            setContent();
        }
    }

    public void update(String value) {
        if(value == null && getVisualContent() == null) {
            //if both are null, no change, nothing to do
        }else if (!inEditMode() && (getVisualContent() == null || !getVisualContent().equals(value))) {
            cmd.createExecuteCmd(this, value);
        }
    }
}
