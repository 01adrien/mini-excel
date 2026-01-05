package excel.view;

import excel.viewmodel.SpreadsheetCellViewModel;
import excel.viewmodel.SpreadsheetViewModel;
import javafx.geometry.Insets;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;

public class BarView extends HBox {
    private final TextField upperInputBar = new TextField();
    private final SpreadsheetViewModel viewModel;

    public BarView(SpreadsheetViewModel viewModel) {
        this.viewModel = viewModel;
        this.setSpacing(10);
        this.setPadding(new Insets(10, 10, 10, 10));
        this.manageComponent();
        HBox.setHgrow(upperInputBar, Priority.ALWAYS);
        this.getChildren().add(upperInputBar);
    }

    private void manageComponent() {
        upperInputBar.textProperty().bindBidirectional(viewModel.getInputValueProperty());

        upperInputBar.disableProperty().bind(viewModel.cellIsSelectedProperty().not());

        upperInputBar.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                int row = viewModel.getSelectedRow();
                int col = viewModel.getSelectedCol();
                String v = upperInputBar.getText();
                SpreadsheetCellViewModel cellVM = viewModel.getCellViewModel(row, col);
                cellVM.update(v);
            }
        });
    }
}
