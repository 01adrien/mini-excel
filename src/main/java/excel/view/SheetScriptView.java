package excel.view;

import java.util.List;
import java.util.Optional;

import org.fxmisc.richtext.CodeArea;
import org.fxmisc.richtext.LineNumberFactory;

import excel.exceptions.SyntaxErrorException;
import excel.model.interpreteradrien.lexer.Lexer;
import excel.model.sheetscript.SheetScriptLexerBuilder;
import excel.model.sheetscript.SheetScriptParser;
import excel.model.sheetscript.expression.DefineExp;
import excel.model.sheetscript.expression.Expression;
import excel.viewmodel.SpreadsheetViewModel;
import javafx.animation.PauseTransition;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.stage.Popup;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.layout.Priority;

public class SheetScriptView extends VBox {

    private final SpreadsheetViewModel viewModel;

    public SheetScriptView(SpreadsheetViewModel viewModel) {
        this.viewModel = viewModel;

        CodeArea codeArea = new CodeArea();
        codeArea.setParagraphGraphicFactory(LineNumberFactory.get(codeArea));

        codeArea.setStyle("-fx-font-family: 'monospace'; -fx-font-size: 13px;");

        VBox.setVgrow(codeArea, Priority.ALWAYS);

        Button saveButton = new Button("Save");
        saveButton.setStyle("-fx-font-size: 12px; -fx-padding: 5px 10px;");
        saveButton.setPrefWidth(100);
        saveButton.setMinWidth(80);
        saveButton.setMaxWidth(120);

        Button viewFunctionsButton = new Button("View Functions");
        viewFunctionsButton.setStyle("-fx-font-size: 12px; -fx-padding: 5px 10px;");
        viewFunctionsButton.setPrefWidth(120);
        viewFunctionsButton.setOnAction(e -> showFunctionsWindow());

        VBox.setMargin(viewFunctionsButton, new Insets(5, 0, 0, 0));

        VBox.setMargin(saveButton, new Insets(10, 0, 0, 0));

        // parse la fonction et l'ajoute dans l'environnement global du sheetModel
        saveButton.setOnAction(event -> {
            String scriptContent = codeArea.getText();
            SheetScriptParser parser = new SheetScriptParser();
            Lexer lexer = new SheetScriptLexerBuilder().build();
            List<Expression> exps = parser.run(lexer.tokenize(scriptContent));

            Optional.of(exps)
                    .filter(e -> e.stream().allMatch(DefineExp.class::isInstance))
                    .ifPresentOrElse(
                            list -> list.forEach(
                                    e -> ((DefineExp) e).interpret(viewModel.getEnv())),
                            SyntaxErrorException::new);

            codeArea.clear();
            // showToast("Function " + exp.getId() + " Saved", 1500);
        });

        saveButton.setAlignment(Pos.CENTER);

        this.getChildren().addAll(codeArea, saveButton, viewFunctionsButton);

        this.setAlignment(Pos.TOP_CENTER);
    }

    private void showFunctionsWindow() {
        Stage functionStage = new Stage();
        functionStage.setTitle("SheetScript Functions");

        VBox vbox = new VBox();
        vbox.setSpacing(10);
        vbox.setPadding(new Insets(10));

        TextArea envContent = new TextArea(viewModel.getEnv().toString());
        envContent.setEditable(false);
        envContent.setWrapText(true);
        envContent.setStyle("-fx-font-family: monospace; -fx-font-size: 12px;");
        VBox.setVgrow(envContent, Priority.ALWAYS);

        Button closeButton = new Button("Close");
        closeButton.setOnAction(e -> functionStage.close());

        vbox.getChildren().addAll(envContent, closeButton);

        Scene scene = new Scene(vbox, 500, 400);
        functionStage.setScene(scene);
        functionStage.show();
    }

    private void showToast(String message, int durationMillis) {
        Label toastLabel = new Label(message);
        toastLabel.setStyle(
                "-fx-background-color: rgba(24, 242, 0, 0.7); " +
                        "-fx-text-fill: black; " +
                        "-fx-padding: 10px; " +
                        "-fx-background-radius: 5px;");

        Popup popup = new Popup();
        popup.getContent().add(toastLabel);

        Stage primaryStage = (Stage) this.getScene().getWindow();

        // Attendre que la scène soit bien positionnée
        this.getScene().getWindow().requestFocus();

        // Centrer le popup dans la fenêtre
        double centerX = primaryStage.getX() + primaryStage.getWidth() / 2;
        double centerY = primaryStage.getY() + 50;

        // Show, then reposition once we know the label dimensions
        popup.show(primaryStage);
        popup.setX(centerX);
        popup.setY(centerY);

        PauseTransition pause = new PauseTransition(Duration.millis(durationMillis));
        pause.setOnFinished(event -> popup.hide());
        pause.play();
    }

}
