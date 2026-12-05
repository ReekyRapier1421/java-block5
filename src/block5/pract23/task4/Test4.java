package block5.pract23.task4;

import java.util.Scanner;

public class Test4 {
    public static void main(String[] args) {
        String input=String.join(" ", args);
        if (args.length==0) {
            System.out.println("введите выражение или нажмите Enter для примера из методички");
            Scanner scanner=new Scanner(System.in);
            if (scanner.hasNextLine()) {
                input=scanner.nextLine();
            }
            if (input.isBlank()) {
                input="1000000*x*x*x*x*x/(x-1)";
            }
        }
        try {
            TripleExpression expression=new ExpressionParser().parse(input);
            System.out.println("x  f");
            for (int x=0; x<=10; x++) {
                try {
                    System.out.println(x+"  "+expression.evaluate(x, 0, 0));
                } catch (ArithmeticException e) {
                    String reason="division by zero".equals(e.getMessage())?"division by zero":"overflow";
                    System.out.println(x+"  "+reason);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}
