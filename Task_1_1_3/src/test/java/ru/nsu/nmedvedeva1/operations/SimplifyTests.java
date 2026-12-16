package ru.nsu.nmedvedeva1.operations;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

/**
 * Тесты на упрощение выражений (правила дополнительного задания).
 */
public class SimplifyTests {

    @Test
    void simplifyConstantAdd() {
        Expression expr = new Add(new Number(3), new Number(5));
        assertEquals("8", expr.simplify().print());
    }

    @Test
    void simplifyConstantMul() {
        Expression expr = new Mul(new Number(2), new Number(3));
        assertEquals("6", expr.simplify().print());
    }

    @Test
    void simplifyConstantSub() {
        Expression expr = new Sub(new Number(10), new Number(4));
        assertEquals("6", expr.simplify().print());
    }

    @Test
    void simplifyConstantDiv() {
        Expression expr = new Div(new Number(10), new Number(2));
        assertEquals("5", expr.simplify().print());
    }

    @Test
    void simplifyNestedConstants() {
        Expression expr = new Add(new Number(3), new Mul(new Number(2), new Number(5)));
        assertEquals("13", expr.simplify().print());
    }

    @Test
    void simplifyNestedConstantsWithVariable() {
        Expression expr = new Add(new Number(3), new Mul(new Number(2), new Variable("x")));
        assertEquals("(3+(2*x))", expr.simplify().print());
    }

    @Test
    void simplifyDoesNotChangeOriginal() {
        Expression orig = new Add(new Number(3), new Mul(new Number(2), new Number(5)));
        Expression simp = orig.simplify();
        assertEquals("(3+(2*5))", orig.print());
        assertEquals("13", simp.print());
        assertNotSame(orig, simp);
    }

    @Test
    void simplifyMulByZeroLeft() {
        Expression expr = new Mul(new Number(0), new Variable("x"));
        assertEquals("0", expr.simplify().print());
    }

    @Test
    void simplifyMulByZeroRight() {
        Expression expr = new Mul(new Variable("x"), new Number(0));
        assertEquals("0", expr.simplify().print());
    }

    @Test
    void simplifyMulByZeroNested() {
        Expression expr = new Add(new Mul(new Number(0), new Variable("x")), new Number(5));
        assertEquals("5", expr.simplify().print());
    }

    @Test
    void simplifyMulByOneLeft() {
        Expression expr = new Mul(new Number(1), new Variable("x"));
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyMulByOneRight() {
        Expression expr = new Mul(new Variable("x"), new Number(1));
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyMulByOneNested() {
        Expression expr = new Add(new Mul(new Number(1),
                new Add(new Number(2), new Variable("x"))), new Number(0));
        assertEquals("(2+x)", expr.simplify().print());
    }

    @Test
    void simplifySubSameVariable() {
        Expression expr = new Sub(new Variable("x"), new Variable("x"));
        assertEquals("0", expr.simplify().print());
    }

    @Test
    void simplifySubSameComplex() {
        Expression expr = new Sub(
                new Add(new Variable("x"), new Number(1)),
                new Add(new Variable("x"), new Number(1)));
        assertEquals("0", expr.simplify().print());
    }

    @Test
    void simplifySubDifferentVariables() {
        Expression expr = new Sub(new Variable("x"), new Variable("y"));
        assertEquals("(x-y)", expr.simplify().print());
    }

    @Test
    void simplifyAddZeroLeft() {
        Expression expr = new Add(new Number(0), new Variable("x"));
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyAddZeroRight() {
        Expression expr = new Add(new Variable("x"), new Number(0));
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyDivByOne() {
        Expression expr = new Div(new Variable("x"), new Number(1));
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyDivByZeroThrows() {
        Expression expr = new Div(new Number(1), new Number(0));
        assertThrows(ArithmeticException.class, expr::simplify);
    }

    @Test
    void simplifyNumberReturnsItself() {
        Expression expr = new Number(42);
        assertEquals("42", expr.simplify().print());
    }

    @Test
    void simplifyVariableReturnsItself() {
        Expression expr = new Variable("x");
        assertEquals("x", expr.simplify().print());
    }

    @Test
    void simplifyCombinedRules() {
        Expression expr = new Sub(
                new Add(new Mul(new Number(0), new Variable("x")),
                        new Mul(new Number(1), new Variable("y"))),
                new Variable("y"));
        assertEquals("0", expr.simplify().print());
    }
}