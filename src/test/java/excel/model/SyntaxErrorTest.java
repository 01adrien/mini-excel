package excel.model;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import excel.exceptions.ErrorMsg;

public class SyntaxErrorTest {
    private SpreadsheetModel spreadsheet;
    private String errorMsgSyntax = ErrorMsg.SYNTAX.toString();

    @BeforeEach
    void setUp() {
        spreadsheet = new SpreadsheetModel(20, 20);
        spreadsheet.setCurrentInterpreter("ADRIEN");
    }

    @Test
    public void testSyntaxError() {
        SpreadsheetCellModel cellA1 = spreadsheet.getCell(0, 0);

        cellA1.set("=+");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=5 /");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=* 10");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=(5 + 3");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=5 + (3 - 2))");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=())");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=true &&");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=|| false");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=true == ");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=5 + 3 - true * 2 / false");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=10 - \"hello\" + 3 * 2 / 1");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=5 * 2 == \"test\" && 3 + false");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=true + false - 10 * 3 / \"world\"");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=5 && 10 || 2 == \"text\" && false");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=not 10 + 2 * \"string\" - false / 5");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=A1 * B1 + \"string\" - C1 == false / D1");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=\"Hello\" + 5 * 2 - \"World\" / 3 && true");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=A1 - 3 + \"text\" * 4 / B1 && C1");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=false * 2 + 3 - true / \"fail\" + 8");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=-true");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());

        cellA1.set("=-\"hello\"");
        assertEquals(errorMsgSyntax, cellA1.getValueProperty().get());
    }

}
