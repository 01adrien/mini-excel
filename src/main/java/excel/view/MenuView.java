package excel.view;
import excel.viewmodel.SpreadsheetViewModel;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;
public class MenuView extends HBox {
    private final SpreadsheetViewModel viewModel;
    public MenuView(SpreadsheetViewModel viewModel){
        this.viewModel = viewModel;
        this.setPadding(new Insets(10, 10, 10, 10));
        this.manageComponent();
    }
    private void manageComponent() {
        Button undo = new Button("undo");
        Button redo = new Button("redo");
        undo.setOnAction(event -> {
            viewModel.undo();
        });
        redo.setOnAction(event -> {
            viewModel.redo();
        });
        this.getChildren().add(undo);
        this.getChildren().add(redo);
    }
}