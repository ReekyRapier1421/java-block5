package block5.pract24.task1;

public record Complex(int real, int image) {
    @Override
    public String toString() {
        return real+(image<0?"":"+")+image+"i";
    }
}
