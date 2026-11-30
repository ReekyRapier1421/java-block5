package block5.pract24.task2;

public class ChairFactory implements AbstractChairFactory {
    public VictorianChair createVictorianChair() {
        return new VictorianChair(100);
    }

    public MagicChair createMagicanChair() {
        return new MagicChair();
    }

    public FunctionalChair createFunctionalChair() {
        return new FunctionalChair();
    }
}
