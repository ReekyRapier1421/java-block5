package block5.pract23.task3;

import block5.pract23.task4.TripleExpression;

public record Variable(String name) implements TripleExpression {
    public int evaluate(int x, int y, int z) {
        return switch (name) {
            case "x"->x;
            case "y"->y;
            case "z"->z;
            default->throw new IllegalArgumentException("неизвестная переменная: "+name);
        };
    }

    public int evaluate(int x) {
        return x;
    }
}
