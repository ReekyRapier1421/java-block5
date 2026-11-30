package block5.pract24.task1;

public class Test1 {
    public static void main(String[] args) {
        ComplexAbstractFactory factory=new ConcreteFactory();
        System.out.println(factory.createComplex());
        System.out.println(factory.CreateComplex(3,-2));
    }
}
