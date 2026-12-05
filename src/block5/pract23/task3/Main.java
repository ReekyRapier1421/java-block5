package block5.pract23.task3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length>1) {
            System.out.println("напишите целый x ");
            return;
        }
        String input;
        if (args.length==0) {
            System.out.println("введите целое значение x");
            Scanner scanner=new Scanner(System.in);
            if (!scanner.hasNextLine()) {
                return;
            }
            input=scanner.nextLine().strip();
        } else {
            input=args[0];
        }
        try {
            int x=Integer.parseInt(input);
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
