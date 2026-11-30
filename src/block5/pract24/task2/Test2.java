package block5.pract24.task2;

public class Test2 {
    public static void main(String[] args) {
        AbstractChairFactory factory=new ChairFactory();
        Client client=new Client();
        VictorianChair victorian=factory.createVictorianChair();
        client.Sit(victorian);
        System.out.println("возраст: "+victorian.getAge());
        MagicChair magic=factory.createMagicanChair();
        client.Sit(magic);
        magic.doMagic();
        FunctionalChair functional=factory.createFunctionalChair();
        client.Sit(functional);
        System.out.println("сумма: "+functional.sum(2, 3));
    }
}
