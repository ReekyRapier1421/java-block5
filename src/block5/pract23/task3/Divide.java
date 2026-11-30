package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public class Divide extends BinaryOperation {
    public Divide(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    protected int apply(int a, int b) {
        if (b==0) {
            throw new ArithmeticException("division by zero");
        }
        return Math.divideExact(a, b);
    }
}
