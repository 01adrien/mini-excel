package excel.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ExcelLibTest {

    private SpreadsheetModel spreadsheet;

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(50, 50);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    void testAverageFunctionWithRangeAndArgs() {
        spreadsheet.getCell(0, 0).set("=10");
        spreadsheet.getCell(1, 0).set("=20");
        spreadsheet.getCell(2, 0).set("=30");

        // AVERAGE with range
        spreadsheet.getCell(3, 0).set("=AVERAGE(A1:A3)");
        assertEquals("20.0", spreadsheet.getCell(3, 0).getValueProperty().get());

        // AVERAGE with separate args
        spreadsheet.getCell(4, 0).set("=AVERAGE(A1, A2, A3)");
        assertEquals("20.0", spreadsheet.getCell(4, 0).getValueProperty().get());
    }

    @Test
    void testMaxFunctionWithRangeAndArgs() {
        spreadsheet.getCell(0, 1).set("=5");
        spreadsheet.getCell(1, 1).set("=15");
        spreadsheet.getCell(2, 1).set("=10");

        spreadsheet.getCell(3, 1).set("=MAX(B1:B3)");
        assertEquals("15.0", spreadsheet.getCell(3, 1).getValueProperty().get());

        spreadsheet.getCell(4, 1).set("=MAX(B1, B2, B3)");
        assertEquals("15.0", spreadsheet.getCell(4, 1).getValueProperty().get());
    }

    @Test
    void testMinFunctionWithRangeAndArgs() {
        spreadsheet.getCell(0, 2).set("=5");
        spreadsheet.getCell(1, 2).set("=15");
        spreadsheet.getCell(2, 2).set("=10");

        spreadsheet.getCell(3, 2).set("=MIN(C1:C3)");
        assertEquals("5.0", spreadsheet.getCell(3, 2).getValueProperty().get());

        spreadsheet.getCell(4, 2).set("=MIN(C1, C2, C3)");
        assertEquals("5.0", spreadsheet.getCell(4, 2).getValueProperty().get());
    }

    @Test
    void testProductFunctionWithRangeAndArgs() {
        spreadsheet.getCell(0, 3).set("=2");
        spreadsheet.getCell(1, 3).set("=3");
        spreadsheet.getCell(2, 3).set("=4");

        spreadsheet.getCell(3, 3).set("=PRODUCT(D1:D3)");
        assertEquals("24.0", spreadsheet.getCell(3, 3).getValueProperty().get());

        spreadsheet.getCell(4, 3).set("=PRODUCT(D1, D2, D3)");
        assertEquals("24.0", spreadsheet.getCell(4, 3).getValueProperty().get());
    }

    @Test
    void testIsNumberFunction() {
        spreadsheet.getCell(5, 0).set("=42");
        spreadsheet.getCell(5, 1).set("=\"Hello\"");
        spreadsheet.getCell(5, 2).set("=IS_NUMBER(A6)");
        spreadsheet.getCell(5, 3).set("=IS_NUMBER(B6)");

        assertEquals("true", spreadsheet.getCell(5, 2).getValueProperty().get());
        assertEquals("false", spreadsheet.getCell(5, 3).getValueProperty().get());
    }

    @Test
    void testAbsFunction() {
        spreadsheet.getCell(6, 0).set("=-10");
        spreadsheet.getCell(6, 1).set("=ABS(A7)");

        assertEquals("10.0", spreadsheet.getCell(6, 1).getValueProperty().get());
    }

    @Test
    void testSqrtFunction() {
        spreadsheet.getCell(7, 0).set("=25");
        spreadsheet.getCell(7, 1).set("=SQRT(A8)");

        assertEquals("5.0", spreadsheet.getCell(7, 1).getValueProperty().get());
    }

    @Test
    void testLenFunction() {
        spreadsheet.getCell(8, 0).set("=\"Hello\"");
        spreadsheet.getCell(8, 1).set("=LEN(A9)");

        assertEquals("5.0", spreadsheet.getCell(8, 1).getValueProperty().get());
    }

    @Test
    void testUpperFunction() {
        spreadsheet.getCell(9, 0).set("=\"hello\"");
        spreadsheet.getCell(9, 1).set("=UPPER(A10)");

        assertEquals("HELLO", spreadsheet.getCell(9, 1).getValueProperty().get());
    }

    @Test
    void testLowerFunction() {
        spreadsheet.getCell(10, 0).set("=\"HELLO\"");
        spreadsheet.getCell(10, 1).set("=LOWER(A11)");

        assertEquals("hello", spreadsheet.getCell(10, 1).getValueProperty().get());
    }

    @Test
    void testCondFunction() {
        spreadsheet.getCell(11, 0).set("=true");
        spreadsheet.getCell(11, 1).set("=10");
        spreadsheet.getCell(11, 2).set("=20");
        spreadsheet.getCell(11, 3).set("=COND(A12, B12, C12)");

        assertEquals("10.0", spreadsheet.getCell(11, 3).getValueProperty().get());
    }

    @Test
    void testTypeFunction() {
        spreadsheet.getCell(12, 0).set("=42");
        spreadsheet.getCell(12, 1).set("=TYPE(A13)");

        assertEquals("NUMBER", spreadsheet.getCell(12, 1).getValueProperty().get());
    }

    @Test
    void testNestedFunction() {
        // Initialisation des cellules
        spreadsheet.getCell(0, 0).set("=1"); // A1
        spreadsheet.getCell(0, 1).set("=2"); // B1
        spreadsheet.getCell(0, 2).set("=3"); // C1
        spreadsheet.getCell(1, 1).set("=4"); // B2
        spreadsheet.getCell(1, 2).set("=5"); // C2
        spreadsheet.getCell(0, 3).set("=-6"); // D1

        // Cellule cible : =SUM(ABS(D1), SUM(B1:C2), A1)
        // ABS(D1) = 6
        // SUM(B1:C2) = 2 + 3 + 4 + 5 = 14
        // A1 = 1
        // Total attendu : 6 + 14 + 1 = 21

        spreadsheet.getCell(2, 2).set("=SUM(ABS(D1), SUM(B1:C2), A1)");
        assertEquals("21.0", spreadsheet.getCell(2, 2).getValueProperty().get());
    }

}
