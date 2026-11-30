package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public class Subtract extends BinaryOperation {
    public Subtract(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    protected int apply(int a, int b) {
        return Math.subtractExact(a, b);
    }
}
