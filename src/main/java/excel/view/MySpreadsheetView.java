package excel.view;

import excel.viewmodel.SpreadsheetCellViewModel;
import excel.viewmodel.SpreadsheetViewModel;
import javafx.beans.InvalidationListener;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.scene.control.TablePosition;

import org.controlsfx.control.spreadsheet.GridBase;
import org.controlsfx.control.spreadsheet.SpreadsheetCell;
import org.controlsfx.control.spreadsheet.SpreadsheetCellType;
import org.controlsfx.control.spreadsheet.SpreadsheetView;

import java.util.Objects;

public class MySpreadsheetView extends SpreadsheetView {
    private static final int CELL_PREF_WIDTH = 150;
    SpreadsheetViewModel viewModel;
    GridBase grid;
    SpreadsheetCell selectedCell;
    SpreadsheetCellViewModel previousCellVM;


    public MySpreadsheetView(SpreadsheetViewModel viewModel) {
        this.viewModel = viewModel;
        this.grid = createGrid();
        this.setGrid(this.grid);

        layoutSpreadSheet();
        addSelectionAndEditionListener();
    }

    private GridBase createGrid() {
        GridBase grid = new GridBase(viewModel.getRowCount(), viewModel.getColumnCount());
        ObservableList<ObservableList<SpreadsheetCell>> rows = FXCollections.observableArrayList();
        for (int row = 0; row < grid.getRowCount(); ++row) {
            final ObservableList<SpreadsheetCell> list = FXCollections.observableArrayList();
            for (int column = 0; column < grid.getColumnCount(); ++column) {
                SpreadsheetCell cell = SpreadsheetCellType.STRING.createCell(row, column, 1, 1, null);
                SpreadsheetCellViewModel cellVM = viewModel.getCellViewModel(row, column); // On obtient la ref vers le VM de la cellule
                cellVM.setCellContentProperty(cell.itemProperty()); // On passe la ref de itemProperty au VM

                //listens to changes on cells input
                cell.itemProperty().addListener((observableValue, oldVal, newVal) -> {
                    if (!Objects.equals(oldVal, newVal)) {
                        //cellVM.setCellValue((String) newVal);
                        cellVM.update((String) newVal);
                    }
                });

                //listens to changes on model
                cellVM.getCellValueProperty().addListener((observableValue, oldVal, newVal) -> {
                    if (!Objects.equals(oldVal, newVal) && (previousCellVM == null || !previousCellVM.inEditMode())) {
                        cellVM.setContent();
                    }
                });
                list.add(cell);
            }
            rows.add(list);
        }
        grid.setRows(rows);
        return grid;
    }

    private void layoutSpreadSheet() {
        for (int column = 0; column < grid.getColumnCount(); column++) {
            this.getColumns().get(column).setPrefWidth(CELL_PREF_WIDTH);
        }
    }

    @SuppressWarnings("rawtypes")
    private void addSelectionAndEditionListener() {
        // listens for selected cells, shows selected cell's formula in the upper
        this.getSelectionModel().getSelectedCells().addListener((ListChangeListener<? super TablePosition>) change -> {
            if(change.getList().isEmpty()){
                viewModel.setCellIsSelected(false);
            }else{
                viewModel.setCellIsSelected(true);
            }
            while (change.next()) {
                if (change.wasAdded() && !this.getSelectionModel().getSelectedCells().isEmpty()) {
                    TablePosition<?, ?> selectedCell = this.getSelectionModel().getSelectedCells().get(0);
                    int row = selectedCell.getRow();
                    int col = selectedCell.getColumn();
                    viewModel.setInputText(viewModel.getCellFormula(row, col));
                    viewModel.setSelectedCol(col);
                    viewModel.setSelectedRow(row);
                }
            }
        });

        //listens to cells being edited
        this.editingCellProperty().addListener((observableValue, oldVal, newVal) -> {
            if (newVal != null) {
                if(!getSelectionModel().getSelectedCells().isEmpty()) {
                    var tablePos = getSelectionModel().getSelectedCells().get(0);
                    int row = tablePos.getRow(), col = tablePos.getColumn();
                    //on current cell : inserts formula when double-click (edit mode)
                    SpreadsheetCellViewModel cellVM = viewModel.getCellViewModel(row, col);
                    cellVM.insertFormula();
                }
            }
        });

        //listens to selection changes
        this.getSelectionModel().getSelectedCells().addListener((InvalidationListener) il -> {
            if(!getSelectionModel().getSelectedCells().isEmpty()) {
                if(!getSelectionModel().getSelectedCells().isEmpty()) {

                    var tablePos = getSelectionModel().getSelectedCells().get(0);
                    int row = tablePos.getRow(), col = tablePos.getColumn();

                    if (!getSelectionModel().getSelectedCells().isEmpty()) {
                        // when selecting a new cell, the previously selected cell is still stored in selectedCell
                        SpreadsheetCell previousCell = selectedCell;
                        // get the current selected cell
                        SpreadsheetCell currentCell = this.getGrid().getRows().get(row).get(col);
                        //reinsert the value on the previously select cell if necessary (potentially still showing formula)
                        if (previousCell != null && !currentCell.equals(previousCell)) {
                            previousCellVM = viewModel.getCellViewModel(previousCell.getRow(), previousCell.getColumn());
                            // tells the cell ViewModel of the previously selected cell to reinsert value
                            previousCellVM.reinsertValue();
                        }
                        selectedCell = currentCell;
                    }
                }
            }
        });
    }
}
