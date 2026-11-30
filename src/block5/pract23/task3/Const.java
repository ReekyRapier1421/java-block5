package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public record Const(int value) implements TripleExpression {
    public int evaluate(int x, int y, int z) {
        return value;
    }
}
