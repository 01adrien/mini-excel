module excel {
    requires javafx.controls;
    requires javafx.fxml;
    requires org.controlsfx.controls;
    requires javafx.base;
    requires javafx.graphics;
    requires org.fxmisc.richtext;
    // requires org.fxmisc.richtext;
    // requires component.inspector.fx;

    // Ajoute ces ouvertures pour que JUnit puisse accéder aux tests
    // opens excel.model to org.junit.jupiter.api, org.junit.platform.commons;
    opens excel.model to org.junit.platform.suite.api, org.junit.jupiter.api, org.junit.platform.commons;

    exports excel;
    exports excel.model;
    exports excel.viewmodel;
    exports excel.exceptions;
    exports excel.model.interpreteradrien.expression;
    exports excel.model.interpreteradrien.parser;
    exports excel.model.interpreteradrien.lexer;
    exports excel.model.interpreteradrien.value;

    opens excel to javafx.fxml;

}
