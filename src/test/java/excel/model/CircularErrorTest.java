package excel.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excel.exceptions.ErrorMsg;

public class CircularErrorTest {

    private SpreadsheetModel spreadsheet;
    private String errorMsgCircularRef = ErrorMsg.CIRCULAR_REF.toString();
    private String errorMsgValue = ErrorMsg.VALUE.toString();

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(20, 20);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    public void testSelfReferencingCell() {
        SpreadsheetCellModel A1 = spreadsheet.getCell(0, 0);
        A1.set("=A1");
        assertEquals(errorMsgCircularRef, A1.getValueProperty().get());
    }

    @Test
    void testCircularReferenceLargeChain() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);

        cellA1.set("=10");
        cellB1.set("=20");
        cellC1.set("=30");
        cellD1.set("=40");

        cellA1.set("=B1");
        cellB1.set("=C1");
        cellC1.set("=D1");
        cellD1.set("=A1");

        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellB1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellC1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellD1.getValueProperty().get());
    }

    @Test
    void testComplexCircularReference() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=10");
        cellB1.set("=20");
        cellC1.set("=30");
        cellD1.set("=40");
        cellE1.set("=50");

        cellA1.set("=B1 + C1");
        cellB1.set("=C1 * 2");
        cellC1.set("=D1 - 3");
        cellD1.set("=E1 / 2");
        cellE1.set("=A1 + 5"); // Boucle complète: A1 → B1 → C1 → D1 → E1 → A1

        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellB1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellC1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellD1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellE1.getValueProperty().get());
    }

    @Test
    void testReusedCellCircularReference() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);

        cellA1.set("=B1 + C1");
        cellB1.set("=C1 * 2");
        cellC1.set("=D1 - A1"); // A1 est réutilisé ici, créant une boucle
        cellD1.set("=A1 + 1");

        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellB1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellC1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellD1.getValueProperty().get());
    }

    @Test
    void testAssignUndefinedCellAndCircularRef() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);

        cellA1.set("=B1");
        assertEquals(errorMsgValue, cellA1.getValueProperty().get());

        cellB1.set("=A1");
        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellB1.getValueProperty().get());
    }

    @Test
    void testIndirectCircularReference() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=B1 + 5");
        cellB1.set("=C1 * 2");
        cellC1.set("=D1 - 3");
        cellD1.set("=E1 / 2");
        cellE1.set("=B1 + 1"); // Boucle cachée via B1

        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellB1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellC1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellD1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellE1.getValueProperty().get());
    }

    @Test
    void testPartialCircularReference() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=10");
        cellB1.set("=20");
        cellC1.set("=30");
        cellD1.set("=40");
        cellE1.set("=50");

        cellA1.set("=B1 + C1");
        cellB1.set("=D1 - 2");
        cellC1.set("=A1 * 3"); // Dépendance circulaire A1 ↔ C1
        cellD1.set("=E1 + 5"); // D1 et E1 ne sont pas dans la boucle
        cellE1.set("=100");

        assertEquals(errorMsgCircularRef, cellA1.getValueProperty().get());
        assertEquals(errorMsgCircularRef, cellC1.getValueProperty().get());
        assertEquals("103.0", cellB1.getValueProperty().get());
        assertNotEquals(errorMsgCircularRef, cellD1.getValueProperty().get());
        assertEquals("100.0", cellE1.getValueProperty().get());
    }

    @Test
    public void testCircularRefWithFunction() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=10");
        cellB1.set("20");
        cellC1.set("=30");
        cellD1.set("=40");
        cellE1.set("50");

        cellD1.set("=SUM(A1:E1)");

        assertEquals(errorMsgCircularRef, cellD1.getValueProperty().get());

        cellA1.set("=B1");
        cellB1.set("=A1");
        cellC1.set("=30");
        cellD1.set("=40");
        cellE1.set("50");

        cellE1.set("=SUM(A1:D1)");
        assertEquals(errorMsgCircularRef, cellE1.getValueProperty().get());
    }

}