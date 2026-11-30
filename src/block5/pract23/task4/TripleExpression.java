package block5.pract23.task4;

public interface TripleExpression {
    int evaluate(int x, int y, int z);

    default int evaluate(int x) {
        return evaluate(x, x, x);
    }
}
