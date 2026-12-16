package ru.nsu.nmedvedeva1.operations;

import java.util.Map;

/**
 * Класс для умножения.
 * */
public class Mul extends Expression {
    private final Expression left;
    private final Expression right;
    
    /**
     * Создаёт выражение произведения.
     *
     * @param left  левый операнд
     * @param right правый операнд
     */
    public Mul(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    /**
     * Возвращает строковое представление произведения в скобках.
     *
     * @return строка вида "(left*right)"
     */
    @Override
    public String print() {
        return "(" + left.print() + "*" + right.print() + ")";
    }

    /**
     * Производная произведения по формуле раскладываем.
     *
     * @param var имя переменной
     * @return новое выражение — сумма двух произведений
     */
    @Override
    public Expression derivative(String var) {
        return new Add(new Mul(left.derivative(var), right), new Mul(left, right.derivative(var)));
    }

    /**
     * Вычисляет произведение значений левого и правого операндов.
     *
     * @param values словарь значений переменных
     * @return произведение значений left * right
     */
    @Override
    public int eval(Map<String, Integer> values) {
        int leftValue = left.eval(values);
        int rightValue = right.eval(values);
        return leftValue * rightValue;
    }

    /**
     * Упрощает произведение: рекурсивно упрощает операнды, сворачивает константы,
     * заменяет умножение на 0 - на 0, умножение на 1 — на второй множитель.
     *
     * @return новое упрощённое выражение
     */
    @Override
    public Expression simplify() {
        Expression l = left.simplify();
        Expression r = right.simplify();

        if (l instanceof Number && r instanceof Number) {
            return new Number(((Number) l).getValue() * ((Number) r).getValue());
        }
        if (l instanceof Number && ((Number) l).getValue() == 0) {
            return new Number(0);
        }
        if (r instanceof Number && ((Number) r).getValue() == 0) {
            return new Number(0);
        }
        if (l instanceof Number && ((Number) l).getValue() == 1) {
            return r;
        }
        if (r instanceof Number && ((Number) r).getValue() == 1) {
            return l;
        }

        return new Mul(l, r);
    }
}
