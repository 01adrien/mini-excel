package excel.view;

import excel.viewmodel.SpreadsheetViewModel;
import javafx.geometry.Insets;
import javafx.scene.control.Tab;
import javafx.scene.control.TabPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

public class MainView extends BorderPane {
    SpreadsheetViewModel viewModel;

    public MainView(SpreadsheetViewModel viewModel) {
        this.viewModel = viewModel;
        layoutControls();
    }

    private void layoutControls() {
        setTop(new VBox(new MenuView(viewModel), new BarView(viewModel)));

        // Crée les deux onglets
        TabPane tabPane = new TabPane();

        // Onglet Spreadsheet
        Tab spreadsheetTab = new Tab("Feuille de calcul");
        spreadsheetTab.setClosable(false);
        spreadsheetTab.setContent(new MySpreadsheetView(viewModel));

        // Onglet éditeur SheetScript
        Tab editorTab = new Tab("Éditeur SheetScript");
        editorTab.setClosable(false);
        editorTab.setContent(new SheetScriptView(viewModel));

        tabPane.getTabs().addAll(spreadsheetTab, editorTab);

        setCenter(tabPane);
        setBottom(new FooterView(viewModel));
        setMargin(getTop(), new Insets(10, 10, 0, 10));
        setMargin(getCenter(), new Insets(10));
        setMargin(getBottom(), new Insets(10, 10, 0, 10));
    }

}
