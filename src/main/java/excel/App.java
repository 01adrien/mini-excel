package excel;

import excel.model.SpreadsheetModel;
import excel.view.MainView;
import excel.viewmodel.SpreadsheetViewModel;
import javafx.application.Application;
import javafx.geometry.Rectangle2D;
import javafx.scene.Scene;
import javafx.stage.Screen;
import javafx.stage.Stage;

public class App extends Application {

    @Override
    public void start(Stage primaryStage) {

        SpreadsheetModel model = new SpreadsheetModel(20, 8);
        SpreadsheetViewModel viewModel = new SpreadsheetViewModel(model);

        MainView root = new MainView(viewModel);

        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double windowWidth = screenBounds.getWidth() / 2;
        // double windowHeight = screenBounds.getHeight();
        double windowHeight = 500;

        Scene scene = new Scene(root, windowWidth, windowHeight);

        primaryStage.setTitle("Spreadsheet");
        primaryStage.setScene(scene);

        primaryStage.setY(0);
        primaryStage.setX(0);
        primaryStage.sizeToScene();
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }

}
