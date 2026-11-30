package block5.pract23.task3;

public class Main {
    public static void main(String[] args) {
        if (args.length!=1) {
            System.out.println("передайте целое значение x в аргументах программы");
            return;
        }
        try {
            int x=Integer.parseInt(args[0]);
            Variable variable=new Variable("x");
            Add expression=new Add(new Subtract(new Multiply(variable, variable),
                    new Multiply(new Const(2), variable)), new Const(1));
            System.out.println(expression.evaluate(x));
        } catch (NumberFormatException e) {
            System.out.println("ожидалось целое число");
        } catch (ArithmeticException e) {
            System.out.println("overflow");
        }
    }
}
