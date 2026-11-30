package block5.pract22.task1;

import java.util.ArrayDeque;
import java.util.Deque;

public class RpnCalculator {
    public double calculate(String expression) {
        if (expression==null || expression.isBlank()) {
            throw new IllegalArgumentException("введите выражение");
        }
        Deque<Double> stack=new ArrayDeque<>();
        for (String token : expression.strip().split("\\s+")) {
            if (token.length()==1 && "+-*/".contains(token)) {
                if (stack.size()<2) {
                    throw new IllegalArgumentException("невозможно выполнить POP для пустого стека");
                }
                double right=stack.pop();
                double left=stack.pop();
                if (token.equals("/") && right==0) {
                    throw new IllegalArgumentException("деление на ноль");
                }
                double result=switch (token) {
                    case "+"->left+right;
                    case "-"->left-right;
                    case "*"->left * right;
                    default->left / right;
                };


                stack.push(finite(result));
            } else {
                try {
                    stack.push(finite(Double.parseDouble(token)));
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("неизвестный элемент: "+token);
                }
            }
        }
        if (stack.size()!=1) {
            throw new IllegalArgumentException("в стеке остались лишние числа");
        }
        return stack.pop();
    }

    private double finite(double value) {
        if (!Double.isFinite(value)) {
            throw new IllegalArgumentException("число вне диапазона");
        }
        return value;
    }
}
