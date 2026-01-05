package excel.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excel.exceptions.ErrorMsg;

public class UnaryFunctionTest {

    private SpreadsheetModel spreadsheet;
    private String errorMsgValue = ErrorMsg.VALUE.toString();
    private String errorMsgSyntax = ErrorMsg.SYNTAX.toString();
    private String errormsgCircularRef = ErrorMsg.CIRCULAR_REF.toString();

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(50, 50);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    void testUnaryFunctionsWithLiteralsAndRefs() {
        // ABS
        spreadsheet.getCell(0, 0).set("=-5"); // A1
        spreadsheet.getCell(0, 1).set("=ABS(-10)"); // B1
        spreadsheet.getCell(0, 2).set("=ABS(A1)"); // C1
        spreadsheet.getCell(0, 3).set("=ABS(\"text\")"); // D1 (type error)

        assertEquals("10.0", spreadsheet.getCell(0, 1).getValueProperty().get());
        assertEquals("5.0", spreadsheet.getCell(0, 2).getValueProperty().get());
        assertEquals(errorMsgValue, spreadsheet.getCell(0, 3).getValueProperty().get());

        // SQRT
        spreadsheet.getCell(1, 0).set("=25"); // A2
        spreadsheet.getCell(1, 1).set("=SQRT(16)"); // B2
        spreadsheet.getCell(1, 2).set("=SQRT(A2)"); // C2
        spreadsheet.getCell(1, 3).set("=SQRT(\"oops\")"); // D2

        assertEquals("4.0", spreadsheet.getCell(1, 1).getValueProperty().get());
        assertEquals("5.0", spreadsheet.getCell(1, 2).getValueProperty().get());
        assertEquals(errorMsgValue, spreadsheet.getCell(1, 3).getValueProperty().get());

        // LEN
        spreadsheet.getCell(2, 0).set("=\"Hello\""); // A3
        spreadsheet.getCell(2, 1).set("=LEN(\"World\")"); // B3
        spreadsheet.getCell(2, 2).set("=LEN(A3)"); // C3
        spreadsheet.getCell(2, 3).set("=LEN(123)"); // D3

        assertEquals("5.0", spreadsheet.getCell(2, 1).getValueProperty().get());
        assertEquals("5.0", spreadsheet.getCell(2, 2).getValueProperty().get());
        assertEquals(errorMsgValue, spreadsheet.getCell(2, 3).getValueProperty().get());

        // UPPER
        spreadsheet.getCell(3, 0).set("=\"hello\""); // A4
        spreadsheet.getCell(3, 1).set("=UPPER(\"excel\")"); // B4
        spreadsheet.getCell(3, 2).set("=UPPER(A4)"); // C4
        spreadsheet.getCell(3, 3).set("=UPPER(42)"); // D4

        assertEquals("EXCEL", spreadsheet.getCell(3, 1).getValueProperty().get());
        assertEquals("HELLO", spreadsheet.getCell(3, 2).getValueProperty().get());
        assertEquals(errorMsgValue, spreadsheet.getCell(3, 3).getValueProperty().get());

        // LOWER
        spreadsheet.getCell(4, 0).set("=\"HELLO\""); // A5
        spreadsheet.getCell(4, 1).set("=LOWER(\"WORLD\")"); // B5
        spreadsheet.getCell(4, 2).set("=LOWER(A5)"); // C5
        spreadsheet.getCell(4, 3).set("=LOWER(999)"); // D5

        assertEquals("world", spreadsheet.getCell(4, 1).getValueProperty().get());
        assertEquals("hello", spreadsheet.getCell(4, 2).getValueProperty().get());
        assertEquals(errorMsgValue, spreadsheet.getCell(4, 3).getValueProperty().get());

        // ISNUMBER
        spreadsheet.getCell(5, 0).set("=42"); // A6
        spreadsheet.getCell(5, 1).set("=\"text\""); // B6
        spreadsheet.getCell(5, 2).set("=IS_NUMBER(A6)"); // C6
        spreadsheet.getCell(5, 3).set("=IS_NUMBER(B6)"); // D6
        spreadsheet.getCell(5, 4).set("=IS_NUMBER(\"string\")"); // E6
        spreadsheet.getCell(5, 5).set("=IS_NUMBER(123)"); // F6

        assertEquals("true", spreadsheet.getCell(5, 2).getValueProperty().get());
        assertEquals("false", spreadsheet.getCell(5, 3).getValueProperty().get());
        assertEquals("false", spreadsheet.getCell(5, 4).getValueProperty().get());
        assertEquals("true", spreadsheet.getCell(5, 5).getValueProperty().get());
    }

    @Test
    void testAbsFunctionCircularReference() {

        spreadsheet.getCell(0, 0).set("=ABS(A1)"); // A1 → A1
        assertEquals(errormsgCircularRef, spreadsheet.getCell(0, 0).getValueProperty().get());

        spreadsheet.getCell(0, 1).set("=B1"); // B1 → B1
        spreadsheet.getCell(1, 0).set("=ABS(B1)"); // A2 → B1

        assertEquals(errormsgCircularRef, spreadsheet.getCell(1, 0).getValueProperty().get());

    }

    @Test
    void testSyntaxError() {
        spreadsheet.getCell(0, 0).set("=ABS()");
        assertEquals(errorMsgSyntax, spreadsheet.getCell(0, 0).getValueProperty().get());

        spreadsheet.getCell(0, 0).set("=ABS(");
        assertEquals(errorMsgSyntax, spreadsheet.getCell(0, 0).getValueProperty().get());

        spreadsheet.getCell(0, 0).set("=ABS(8");
        assertEquals(errorMsgSyntax, spreadsheet.getCell(0, 0).getValueProperty().get());

        spreadsheet.getCell(0, 0).set("=ABS(hhf)");
        assertEquals(errorMsgSyntax, spreadsheet.getCell(0, 0).getValueProperty().get());

        spreadsheet.getCell(0, 0).set("=ABS");
        assertEquals(errorMsgSyntax, spreadsheet.getCell(0, 0).getValueProperty().get());
    }

    @Test
    void testNestedFunctionCall() {
        spreadsheet.getCell(0, 0).set("=TYPE(TYPE(-5))");
        assertEquals("STRING", spreadsheet.getCell(0, 0).getValueProperty().get());
    }

    @Test
    void test() {
        spreadsheet.getCell(0, 0).set("=SUM(4, 5, 6, 7)");
    }

}
