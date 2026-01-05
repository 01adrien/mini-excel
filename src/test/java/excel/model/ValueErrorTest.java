package excel.model;

import org.junit.jupiter.api.Test;

import excel.exceptions.ErrorMsg;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;

public class ValueErrorTest {

    private SpreadsheetModel spreadsheet;
    private String errorMsgValue = ErrorMsg.VALUE.toString();
    private String errorMsgSyntax = ErrorMsg.SYNTAX.toString();

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(20, 20);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    void testNumberPlusString() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2); // Cellule pour le calcul

        // Initialisation
        cellA1.set("=10"); // Nombre entier
        cellB1.set("=\"text\""); // Chaîne

        // Test d'addition Nombre + Chaîne
        cellC1.set("=A1 + B1");
        assertEquals(errorMsgValue, cellC1.getValueProperty().get()); // Nombre + Chaîne
    }

    @Test
    void testBooleanTimesNumber() {
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4); // Cellule pour le calcul

        // Initialisation
        cellB1.set("=true"); // Booléen
        cellD1.set("=5"); // Nombre

        // Test de multiplication Booléen * Nombre
        cellE1.set("=B1 * D1");
        assertEquals(errorMsgValue, cellE1.getValueProperty().get()); // Booléen * Nombre
    }

    @Test
    void testStringPlusBoolean() {
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellJ1 = spreadsheet.getCell(0, 9);
        SpreadsheetCellModel cellK1 = spreadsheet.getCell(0, 10); // Cellule pour le calcul

        // Initialisation
        cellC1.set("=\"hello\""); // Chaîne
        cellJ1.set("=true"); // Booléen

        // Test Chaîne + Booléen
        cellK1.set("=C1 + J1");
        assertEquals(errorMsgValue, cellK1.getValueProperty().get()); // Chaîne + Booléen
    }

    @Test
    void testNumberDivideByString() {
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellG1 = spreadsheet.getCell(0, 6);
        SpreadsheetCellModel cellH1 = spreadsheet.getCell(0, 7); // Cellule pour le calcul

        // Initialisation
        cellD1.set("=10"); // Nombre entier
        cellG1.set("=\"world\""); // Chaîne

        // Test de division Nombre / Chaîne
        cellH1.set("=D1 / G1");
        assertEquals(errorMsgValue, cellH1.getValueProperty().get()); // Nombre / Chaîne
    }

    @Test
    void testBooleanGreaterThanNumber() {
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);
        SpreadsheetCellModel cellK1 = spreadsheet.getCell(0, 10);
        SpreadsheetCellModel cellL1 = spreadsheet.getCell(0, 11); // Cellule pour le calcul

        // Initialisation
        cellE1.set("=true"); // Booléen
        cellK1.set("=7"); // Nombre

        // Test de comparaison Booléen > Nombre
        cellL1.set("=E1 > K1");
        assertEquals(errorMsgValue, cellL1.getValueProperty().get()); // Booléen > Nombre
    }

    @Test
    void testNumberAndString() {
        SpreadsheetCellModel cellF1 = spreadsheet.getCell(0, 5);
        SpreadsheetCellModel cellH1 = spreadsheet.getCell(0, 7);
        SpreadsheetCellModel cellI1 = spreadsheet.getCell(0, 8); // Cellule pour le calcul

        // Initialisation
        cellF1.set("=100"); // Nombre entier
        cellH1.set("=\"hello\""); // Chaîne

        // Test de l'opérateur logique Nombre && Chaîne
        cellI1.set("=F1 && H1");
        assertEquals(errorMsgValue, cellI1.getValueProperty().get()); // Nombre && Chaîne
    }

    @Test
    void testStringEqualsNumber() {
        SpreadsheetCellModel cellG1 = spreadsheet.getCell(0, 6);
        SpreadsheetCellModel cellO1 = spreadsheet.getCell(0, 14);
        SpreadsheetCellModel cellP1 = spreadsheet.getCell(0, 15); // Cellule pour le calcul

        // Initialisation
        cellG1.set("=\"hello\""); // Chaîne
        cellO1.set("=3"); // Nombre

        // Test de comparaison Chaîne == Nombre
        cellP1.set("=G1 == O1");
        assertEquals(errorMsgValue, cellP1.getValueProperty().get()); // Chaîne == Nombre
    }

    @Test
    void testNotWithNumber() {
        SpreadsheetCellModel cellH1 = spreadsheet.getCell(0, 7);
        SpreadsheetCellModel cellJ1 = spreadsheet.getCell(0, 9); // Cellule pour le calcul

        // Initialisation
        cellH1.set("=5"); // Nombre entier

        // Test de l'opérateur NOT appliqué à un nombre
        cellJ1.set("=not H1");
        assertEquals(errorMsgValue, cellJ1.getValueProperty().get()); // NOT appliqué à un nombre
    }

    @Test
    void testMixedTypesWithArithmetic() {
        SpreadsheetCellModel cellI1 = spreadsheet.getCell(0, 8);
        SpreadsheetCellModel cellJ1 = spreadsheet.getCell(0, 9);
        SpreadsheetCellModel cellK1 = spreadsheet.getCell(0, 10); // Cellule pour le calcul

        // Initialisation
        cellI1.set("=true"); // Booléen
        cellJ1.set("=5"); // Nombre

        // Test de mélange Booléen + Nombre
        cellK1.set("=I1 + J1");
        assertEquals(errorMsgValue, cellK1.getValueProperty().get()); // Mélange Booléen et Nombre
    }

    @Test
    void testBooleanEqualsString() {
        SpreadsheetCellModel cellJ1 = spreadsheet.getCell(0, 9);
        SpreadsheetCellModel cellM1 = spreadsheet.getCell(0, 12); // Cellule pour le calcul

        // Initialisation
        cellJ1.set("=true"); // Booléen

        // Test de comparaison Booléen == Chaîne
        cellM1.set("=J1 == \"true\"");
        assertEquals(errorMsgValue, cellM1.getValueProperty().get()); // Booléen == Chaîne
    }

    @Test
    void testNotWithString() {
        SpreadsheetCellModel cellO1 = spreadsheet.getCell(0, 14);
        SpreadsheetCellModel cellQ1 = spreadsheet.getCell(0, 16); // Cellule pour le calcul

        // Initialisation
        cellO1.set("=\"hello\""); // Booléen

        // Test de l'opérateur NOT appliqué à un Booléen
        cellQ1.set("=not O1");
        assertEquals(errorMsgValue, cellQ1.getValueProperty().get()); // NOT appliqué à un Booléen
    }

    @Test
    void testStringPlusNumber() {
        SpreadsheetCellModel cellP1 = spreadsheet.getCell(0, 15);
        SpreadsheetCellModel cellM1 = spreadsheet.getCell(0, 12);
        SpreadsheetCellModel cellN1 = spreadsheet.getCell(0, 13); // Cellule pour le calcul

        // Initialisation
        cellP1.set("=\"text\""); // Chaîne
        cellM1.set("=3"); // Nombre

        // Test de l'addition Chaîne + Nombre
        cellN1.set("=P1 + M1");
        assertEquals(errorMsgValue, cellN1.getValueProperty().get()); // Addition Chaîne + Nombre
    }

    @Test
    void testUnaryMinusTypeError() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);

        // Initialisation avec des types non compatibles
        cellA1.set("=\"hello\""); // Chaîne
        cellB1.set("=true"); // Booléen
        cellC1.set("=5.5"); // Nombre décimal valide

        // Test du moins unaire sur des types non compatibles
        cellA1.set("=-C1"); // - "hello"
        assertEquals("-5.5", cellA1.getValueProperty().get());
        cellA1.set("=\"hello\"");

        cellB1.set("=-A1"); // - true
        assertEquals(errorMsgValue, cellB1.getValueProperty().get());
        cellB1.set("=true");

        // Test du moins unaire valide (doit fonctionner)
        cellC1.set("=-B1"); // - 5.5
        assertEquals(errorMsgValue, cellC1.getValueProperty().get());
    }

    @Test
    void testMixedTypesInExpression() {
        SpreadsheetCellModel cellN1 = spreadsheet.getCell(0, 13);
        SpreadsheetCellModel cellO1 = spreadsheet.getCell(0, 14);
        SpreadsheetCellModel cellP1 = spreadsheet.getCell(0, 15); // Cellule pour le calcul

        // Initialisation
        cellN1.set("=5"); // Nombre
        cellO1.set("=\"text\""); // Chaîne

        // Test de mélange de types (Nombre + Chaîne)
        cellP1.set("=N1 + O1");
        assertEquals(errorMsgValue, cellP1.getValueProperty().get()); // Mélange Nombre + Chaîne
    }

    @Test
    void testOperationWithFourCells() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3); // Cellule pour le calcul

        // Initialisation des cellules avec des types différents
        cellA1.set("=10"); // Nombre entier
        cellB1.set("=\"hello\""); // Chaîne
        cellC1.set("=true"); // Booléen
        cellD1.set("=5.5"); // Nombre décimal

        // Test d'une opération invalide avec 4 cellules : (Nombre + Chaîne) * Booléen /
        // Nombre décimal
        cellD1.set("=A1 + B1 * C1 / D1"); // (10 + \"hello\") * true / 5.5
        assertEquals(errorMsgValue, cellD1.getValueProperty().get()); // Nombre + Chaîne * Booléen / Nombre décimal
    }

    @Test
    public void testSyntaxErrorPropagation() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);

        cellA1.set("=78");
        cellB1.set("=A1 + 9 + 1");
        cellC1.set("=A1");
        cellD1.set("=8 * 9 - A1");
        cellA1.set("=12 + true");

        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());
        assertEquals(errorMsgValue, cellB1.getValueProperty().get());
        assertEquals(errorMsgValue, cellC1.getValueProperty().get());
        assertEquals(errorMsgValue, cellD1.getValueProperty().get());
    }

    @Test
    public void testValueErrorFunctionWithSyntaxError() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);

        cellA1.set("5");
        cellB1.set("=5");
        cellC1.set("=//");
        cellD1.set("=SUM(A1:C1)");

        assertEquals(errorMsgValue, cellD1.getValueProperty().get());

    }

}
