package excel.view;

import excel.viewmodel.SpreadsheetViewModel;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class FooterView extends HBox {

    private final SpreadsheetViewModel viewModel;

    public FooterView(SpreadsheetViewModel viewModel) {
        this.viewModel = viewModel;
        this.setPadding(new Insets(0, 0, 20, 0));
        manageComponent();
    }

    private void manageComponent() {
        Label label = new Label("Sélectionnez un interpreteur :");

        RadioButton option1 = new RadioButton("FRANCISCO");
        RadioButton option2 = new RadioButton("ADRIEN");
        RadioButton option3 = new RadioButton("AUDRY");

        ToggleGroup group = new ToggleGroup();
        option1.setToggleGroup(group);
        option2.setToggleGroup(group);
        option3.setToggleGroup(group);

        group.getToggles().stream()
                .map(toggle -> (RadioButton) toggle)
                .filter(radioButton -> radioButton.getText().equals(viewModel.getCurrentInterpreter()))
                .findFirst()
                .ifPresent(radioButton -> radioButton.setSelected(true));

        group.selectedToggleProperty().addListener((obs, oldToggle, newToggle) -> {
            if (newToggle != null) {
                String name = ((RadioButton) newToggle).getText();
                viewModel.setCurrentInterpreter(name);
            }
        });

        HBox hbox = new HBox(10, option1, option2, option3);
        hbox.setAlignment(Pos.CENTER);

        VBox vbox = new VBox(10, label, hbox);
        vbox.setAlignment(Pos.CENTER);

        this.getChildren().add(vbox);
        this.setAlignment(Pos.CENTER);
    }
}
