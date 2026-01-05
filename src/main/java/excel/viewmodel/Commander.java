package excel.viewmodel;

import java.util.ArrayList;
import java.util.List;

public class Commander {

    SpreadsheetViewModel spreadsheetViewModel;
    List<Commande> undoStack = new ArrayList<Commande>();
    List<Commande> redoStack = new ArrayList<Commande>();

    public Commander(SpreadsheetViewModel spreadsheetViewModel){
        this.spreadsheetViewModel = spreadsheetViewModel;
    }

    public void createExecuteCmd(SpreadsheetCellViewModel cellVM, String newVal){
        undoStack.add(new Commande(cellVM,cellVM.getFormula(),newVal));
        cellVM.setCellValue(newVal);
        if(!redoStack.isEmpty()){
            redoStack.clear();
        }
    }

    public void undo(){
        if(!undoStack.isEmpty()){
            Commande command = undoStack.remove(undoStack.size()-1);
            redoStack.add(command);
            command.undo();
        }
    }

    public void redo(){
        if(!redoStack.isEmpty()){
            Commande commande = redoStack.remove(redoStack.size()-1);
            undoStack.add(commande);
            commande.execute();
        }
    }

    private class Commande {
        private SpreadsheetCellViewModel cellVM;
        private String oldValue ;
        private String newValue ;

        public Commande(SpreadsheetCellViewModel cellVM, String oldValue, String newValue){
            this.cellVM = cellVM;
            this.oldValue = oldValue;
            this.newValue = newValue;
        }

        public SpreadsheetCellViewModel getCellVM() {
            return cellVM;
        }

        public String getOldValue() {
            return oldValue;
        }

        public String getNewValue() {
            return newValue;
        }

        public void execute(){
            cellVM.setCellValue(newValue);
        }
        public void undo(){
            cellVM.setCellValue(oldValue);
        }
    }

}
