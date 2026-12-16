package ru.nsu.nmedvedeva1.operations;

/**
* Точка входа в программу.
* */
public class Main {
    /**
    * Запуск работы с примером.
    * */
    static void main(String[] args) {
        // 1. Печать
        Expression e = new Add(new Number(3), new Mul(new Number(2), new Variable("x")));
        System.out.println(e.print()); // (3+(2*x))

// 2. Дифференцирование
        System.out.println(e.derivative("x").print()); // (0+((0*x)+(2*1)))

// 3. Вычисление
        System.out.println(e.eval("x = 10; y = 13")); // 23

// 4. Парсинг со скобками
        Expression p1 = Parsing.toParse("(3+(2*x))");
        System.out.println(p1.print()); // (3+(2*x))

// 5. Парсинг без внешних скобок
        Expression p2 = Parsing.toParse("3+(2*x)");
        System.out.println(p2.print()); // (3+(2*x))

// 6. Парсинг совсем без скобок (частично)
        Expression p3 = Parsing.toParse("3+2*x");
        System.out.println(p3.print()); // ожидается (3+(2*x)), но проверьте

// 7. Упрощение: константы
        Expression s1 = new Add(new Number(3), new Mul(new Number(2), new Number(5)));
        System.out.println(s1.simplify().print()); // 13

// 8. Упрощение: умножение на 0
        Expression s2 = new Mul(new Number(0), new Variable("x"));
        System.out.println(s2.simplify().print()); // 0

// 9. Упрощение: умножение на 1
        Expression s3 = new Mul(new Number(1), new Variable("x"));
        System.out.println(s3.simplify().print()); // x
        Expression s4 = new Mul(new Variable("x"), new Number(1));
        System.out.println(s4.simplify().print()); // x

// 10. Упрощение: вычитание одинаковых
        Expression s5 = new Sub(new Variable("x"), new Variable("x"));
        System.out.println(s5.simplify().print()); // 0
        Expression s6 = new Sub(new Add(new Variable("x"), new Number(1)),
                new Add(new Variable("x"), new Number(1)));
        System.out.println(s6.simplify().print()); // 0

// 11. Исходное выражение не меняется
        Expression orig = new Add(new Number(3), new Mul(new Number(2), new Variable("x")));
        Expression simp = orig.simplify();
        System.out.println(orig.print()); // (3+(2*x)) — не изменилось
        System.out.println(simp.print()); // (3+(2*x)) — тоже, т.к. есть x

// 12. Деление на 0 в simplify
        try {
            new Div(new Number(1), new Number(0)).simplify();
            System.out.println("FAIL: no exception");
        } catch (ArithmeticException ex) {
            System.out.println("OK: " + ex.getMessage());
        }
    }
}
