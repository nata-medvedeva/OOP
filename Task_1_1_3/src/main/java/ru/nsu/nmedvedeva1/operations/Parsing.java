package ru.nsu.nmedvedeva1.operations;

/**
 * Парсер строк.
 */
public class Parsing {
    /**
     * Разбирает строку в выражении по символам, рекурсивно, по частям.
     * Допускает строку без внешних скобок:
     * если вся строка не обёрнута во внешние скобки, они добавляются автоматически.
     *
     * @param string строка вида в кавычках
     * @return объект Expression выражение
     */
    public static Expression toParse(String string) {
        String str = hasWhitespace(string);

        if (!str.isEmpty() && Character.isDigit(str.charAt(0))) {
            int i = 0;
            while (i < str.length() && Character.isDigit(str.charAt(i))) {
                i++;
            }
            if (i == str.length()) {
                return new Number(Integer.parseInt(str));
            }
        }

        if (!str.isEmpty() && Character.isLetter(str.charAt(0))) {
            int i = 0;
            while (i < str.length() && Character.isLetter(str.charAt(i))) {
                i++;
            }
            if (i == str.length()) {
                return new Variable(str);
            }
        }

        boolean wrapped = false;
        if (str.length() >= 2 && str.charAt(0) == '(' && str.charAt(str.length() - 1) == ')') {
            int depth = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '(') {
                    depth++;
                } else if (str.charAt(i) == ')') {
                    depth--;
                    if (depth == 0 && i < str.length() - 1) {
                        break;
                    }
                    if (depth == 0 && i == str.length() - 1) {
                        wrapped = true;
                    }
                }
            }
        }

        if (!wrapped) {
            str = '(' + str + ')';
        }

        if (str.charAt(0) == '(') {
            int counterOfBrackets = 0;
            int mainOperatorPosition = -1;
            char mainOperator = ' ';

            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '(') {
                    counterOfBrackets++;
                } else if (str.charAt(i) == ')') {
                    counterOfBrackets--;
                } else if (counterOfBrackets == 1 && isOperator(str.charAt(i))) {
                    mainOperatorPosition = i;
                    mainOperator = str.charAt(i);
                    break;
                }
            }

            String leftPart = str.substring(1, mainOperatorPosition);
            String rightPart = str.substring(mainOperatorPosition + 1, str.length() - 1);

            Expression left = toParse(leftPart);
            Expression right = toParse(rightPart);

            if (mainOperator == '+') {
                return new Add(left, right);
            } else if (mainOperator == '-') {
                return new Sub(left, right);
            } else if (mainOperator == '*') {
                return new Mul(left, right);
            } else if (mainOperator == '/') {
                return new Div(left, right);
            } else {
                throw new IllegalArgumentException("Unknown sign: " + mainOperator);
            }
        }
        throw new IllegalArgumentException("Can not to parse the string: " + str);
    }

    /**
     * Удаляет все пробелы из строки.
     *
     * @param str исходная строка
     * @return строка без пробелов
     */
    public static String hasWhitespace(String str) {
        return str.replace(" ", "");
    }

    /**
     * Проверяет, является ли символ оператором (+, -, *, /).
     *
     * @param c проверяемый символ
     * @return true, если символ — оператор
     */
    private static boolean isOperator(char c) {
        return c == '+' || c == '-' || c == '*' || c == '/';
    }
}
