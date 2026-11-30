package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public class Multiply extends BinaryOperation {
    public Multiply(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    protected int apply(int a, int b) {
        return Math.multiplyExact(a, b);
    }
}
