package ru.nsu.nmedvedeva1.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

/**
 * Тесты на парсер строк без внешних скобок (дополнительное задание).
 */
public class ParsingNoBracketsTests {

    @Test
    void parseNumberWithoutBrackets() {
        Expression expr = Parsing.toParse("3");
        assertEquals("3", expr.print());
    }

    @Test
    void parseVariableWithoutBrackets() {
        Expression expr = Parsing.toParse("x");
        assertEquals("x", expr.print());
    }

    @Test
    void parseMultiLetterVariableWithoutBrackets() {
        Expression expr = Parsing.toParse("var");
        assertEquals("var", expr.print());
    }

    @Test
    void parseWithOuterBrackets() {
        Expression expr = Parsing.toParse("(3+(2*x))");
        assertEquals("(3+(2*x))", expr.print());
    }

    @Test
    void parseWithoutOuterBrackets() {
        Expression expr = Parsing.toParse("3+(2*x)");
        assertEquals("(3+(2*x))", expr.print());
    }

    @Test
    void parseWithoutAnyBrackets() {
        Expression expr = Parsing.toParse("3+2*x");
        assertEquals("(3+(2*x))", expr.print());
    }

    @Test
    void parseWithSpaces() {
        Expression expr = Parsing.toParse("3 + 2 * x");
        assertEquals("(3+(2*x))", expr.print());
    }

    @Test
    void parseSimpleAdd() {
        Expression expr = Parsing.toParse("1+2");
        assertEquals("(1+2)", expr.print());
    }

    @Test
    void parseSimpleSub() {
        Expression expr = Parsing.toParse("5-3");
        assertEquals("(5-3)", expr.print());
    }

    @Test
    void parseSimpleMul() {
        Expression expr = Parsing.toParse("2*4");
        assertEquals("(2*4)", expr.print());
    }

    @Test
    void parseSimpleDiv() {
        Expression expr = Parsing.toParse("8/2");
        assertEquals("(8/2)", expr.print());
    }

    @Test
    void parseNestedBracketsWithoutOuter() {
        Expression expr = Parsing.toParse("(2+3)*x");
        assertEquals("((2+3)*x)", expr.print());
    }

    @Test
    void parseAndEval() {
        Expression expr = Parsing.toParse("3+2*x");
        assertEquals(23, expr.eval("x = 10"));
    }

    @Test
    void parseAndDerivative() {
        Expression expr = Parsing.toParse("3+2*x");
        assertEquals("(0+((0*x)+(2*1)))", expr.derivative("x").print());
    }
}