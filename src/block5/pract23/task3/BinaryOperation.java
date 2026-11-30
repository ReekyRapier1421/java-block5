package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public abstract class BinaryOperation implements TripleExpression {
    private final TripleExpression left;
    private final TripleExpression right;

    protected BinaryOperation(TripleExpression left, TripleExpression right) {
        this.left=left;
        this.right=right;
    }

    public int evaluate(int x) {
        return apply(left.evaluate(x), right.evaluate(x));
    }

    public int evaluate(int x, int y, int z) {
        return apply(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    protected abstract int apply(int a, int b);
}
