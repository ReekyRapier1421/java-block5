package block5.pract23.task4;

import block5.pract23.task3.*;

public class ExpressionParser {
    private String input;
    private int index;

    public TripleExpression parse(String expression) {
        if (expression==null) {
            throw new IllegalArgumentException("введите выражение");
        }
        input=expression;
        index=0;
        TripleExpression result=sum();
        skipSpaces();
        if (index!=input.length()) {
            throw error("лишний символ");
        }
        return result;
    }

    private TripleExpression sum() {
        TripleExpression result=product();
        while (true) {
            if (take('+')) {
                result=new Add(result, product());
            } else if (take('-')) {
                result=new Subtract(result, product());
            } else {
                return result;
            }
        }
    }

    private TripleExpression product() {
        TripleExpression result=operand();
        while (true) {
            if (take('*')) {
                result=new Multiply(result, operand());
            } else if (take('/')) {
                result=new Divide(result, operand());
            } else {
                return result;
            }
        }
    }

    private TripleExpression operand() {
        if (take('-')) {
            skipSpaces();
            if (digit()) {
                return number(true);
            }
            return new Subtract(new Const(0), operand());
        }
        if (take('(')) {
            TripleExpression result=sum();
            if (!take(')')) {
                throw error("ожидалась закрывающая скобка");
            }
            return result;
        }
        if (digit()) {
            return number(false);
        }
        if (index<input.length() && "xyz".indexOf(input.charAt(index))>=0) {
            return new Variable(String.valueOf(input.charAt(index++)));
        }
        throw error("ожидалось число, переменная или скобка");
    }

    private Const number(boolean negative) {
        int start=index;
        while (digit()) {
            index++;
        }
        String digits=input.substring(start, index);
        try {
            return new Const(Integer.parseInt(negative?"-"+digits:digits));
        } catch (NumberFormatException e) {
            throw error("константа вне диапазона int");
        }
    }

    private boolean digit() {
        return index<input.length() && Character.isDigit(input.charAt(index));
    }

    private void skipSpaces() {
        while (index<input.length() && Character.isWhitespace(input.charAt(index))) {
            index++;
        }
    }

    private boolean take(char symbol) {
        skipSpaces();
        if (index<input.length() && input.charAt(index)==symbol) {
            index++;
            return true;
        }
        return false;
    }

    private IllegalArgumentException error(String message) {
        return new IllegalArgumentException(message+", позиция "+(index+1));
    }
}
