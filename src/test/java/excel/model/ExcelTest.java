package excel.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExcelTest {

    private SpreadsheetModel spreadsheet;

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(10, 10);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    void testCellValueAssignment() {
        SpreadsheetCellModel cell = spreadsheet.getCell(0, 0);
        cell.set("=42");
        assertEquals("42.0", cell.getValueProperty().get());
    }

    @Test
    void testCellReference() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);

        cellA1.set("=10");
        cellB1.set("=A1");

        assertEquals("10.0", cellB1.getValueProperty().get());
    }

    @Test
    void testCellReferenceUpdate() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);

        cellA1.set("=5");
        cellB1.set("=A1");

        assertEquals("5.0", cellB1.getValueProperty().get());

        cellA1.set("=20.0");
        cellA1.reevaluate();

        assertEquals("20.0", cellB1.getValueProperty().get());
    }

    @Test
    void testMultipleCellReferences() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);

        cellA1.set("=5");
        cellB1.set("=A1");
        cellC1.set("=B1");

        assertEquals("5.0", cellB1.getValueProperty().get());
        assertEquals("5.0", cellC1.getValueProperty().get());

        cellA1.set("=15");
        cellA1.reevaluate();

        assertEquals("15.0", cellB1.getValueProperty().get());
        assertEquals("15.0", cellC1.getValueProperty().get());
    }

    @Test
    void testBooleanOperations() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);

        cellA1.set("=10");
        cellB1.set("=A1 > 5");
        cellC1.set("=A1 == 10");

        assertEquals("true", cellB1.getValueProperty().get());
        assertEquals("true", cellC1.getValueProperty().get());

        cellA1.set("=3");
        cellA1.reevaluate();

        assertEquals("false", cellB1.getValueProperty().get());
        assertEquals("false", cellC1.getValueProperty().get());
    }

    @Test
    void testStringConcatenation() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);

        cellA1.set("=\"Hello\"");
        cellB1.set("=\"World\"");
        cellC1.set("""
                =A1 + " " + B1
                        """);

        assertEquals("Hello World", cellC1.getValueProperty().get());
    }

    @Test
    void testLongMathematicalOperations() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=10");
        cellB1.set("=5");
        cellC1.set("=A1 + B1 * 2");
        cellD1.set("=C1 / 3 + A1");
        cellE1.set("=(D1 - B1) * (A1 / 2)");

        assertEquals("20.0", cellC1.getValueProperty().get());
        // assertEquals("16", cellD1.getValueProperty().get());
        // assertEquals("58,33", cellE1.getValueProperty().get());
    }

    @Test
    void testComplexBooleanExpressions() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);

        cellA1.set("=15");
        cellB1.set("=10");
        cellC1.set("=A1 > B1");
        cellD1.set("=A1 < 20 && B1 > 5");
        cellE1.set("=C1 == true && D1 == true");

        assertEquals("true", cellC1.getValueProperty().get());
        assertEquals("true", cellD1.getValueProperty().get());
        assertEquals("true", cellE1.getValueProperty().get());
    }

    @Test
    void testNestedReferencesAndOperations() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);
        SpreadsheetCellModel cellE1 = spreadsheet.getCell(0, 4);
        SpreadsheetCellModel cellF1 = spreadsheet.getCell(0, 5);

        cellA1.set("=5");
        cellB1.set("=A1 * 2");
        cellC1.set("=B1 + 3");
        cellD1.set("=C1 * 2 - A1");
        cellE1.set("=D1 / B1");
        cellF1.set("=E1 > 3 && D1 < 15");

        assertEquals("10.0", cellB1.getValueProperty().get());
        assertEquals("13.0", cellC1.getValueProperty().get());
        assertEquals("21.0", cellD1.getValueProperty().get());
        assertEquals("2.1", cellE1.getValueProperty().get());
        assertEquals("false", cellF1.getValueProperty().get());
    }

    @Test
    void testComplexStringConcatenation() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);
        SpreadsheetCellModel cellB1 = spreadsheet.getCell(0, 1);
        SpreadsheetCellModel cellC1 = spreadsheet.getCell(0, 2);
        SpreadsheetCellModel cellD1 = spreadsheet.getCell(0, 3);

        cellA1.set("=\"Excel\"");
        cellB1.set("=\"Test\"");
        cellC1.set("""
                =A1 + " " + B1
                """);
        cellD1.set("""
                =C1 + " " + "is fun!"
                """);

        assertEquals("Excel Test", cellC1.getValueProperty().get());
        assertEquals("Excel Test is fun!", cellD1.getValueProperty().get());
    }

    @Test
    void testSumFunction() {
        spreadsheet.getCell(0, 0).set("=10");
        spreadsheet.getCell(0, 1).set("=20");
        spreadsheet.getCell(0, 2).set("=30");
        spreadsheet.getCell(0, 3).set("=SUM(A1:C1)");
        spreadsheet.getCell(0, 4).set("=SUM(A1, B1, C1, D1)");

        assertEquals("60.0", spreadsheet.getCell(0, 3).getValueProperty().get());
        assertEquals("120.0", spreadsheet.getCell(0, 4).getValueProperty().get());
    }

    @Test
    void testAverageFunction() {
        spreadsheet.getCell(0, 0).set("=10");
        spreadsheet.getCell(0, 1).set("=20");
        spreadsheet.getCell(0, 2).set("=30");
        spreadsheet.getCell(0, 3).set("=AVERAGE(A1:C1)");

        assertEquals("20.0", spreadsheet.getCell(0, 3).getValueProperty().get());
    }

    @Test
    void testMinFunction() {
        spreadsheet.getCell(0, 0).set("=45");
        spreadsheet.getCell(0, 1).set("=55");
        spreadsheet.getCell(0, 2).set("=5");
        spreadsheet.getCell(0, 3).set("=MIN(A1:C1)");

        assertEquals("5.0", spreadsheet.getCell(0, 3).getValueProperty().get());
    }

    @Test
    void testMaxFunction() {
        spreadsheet.getCell(0, 0).set("=12");
        spreadsheet.getCell(0, 1).set("=88");
        spreadsheet.getCell(0, 2).set("=54");
        spreadsheet.getCell(0, 3).set("=MAX(A1:C1)");

        assertEquals("88.0", spreadsheet.getCell(0, 3).getValueProperty().get());
    }

    @Test
    void testProductFunction() {
        spreadsheet.getCell(0, 0).set("=2");
        spreadsheet.getCell(0, 1).set("=3");
        spreadsheet.getCell(0, 2).set("=4");
        spreadsheet.getCell(0, 3).set("=PRODUCT(A1:C1)");

        assertEquals("24.0", spreadsheet.getCell(0, 3).getValueProperty().get());
    }
}
