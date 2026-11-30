package block5.pract22.task1;

import java.util.Scanner;

public class Test1 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("введите выражение");
        if (input.hasNextLine()) {
            try {
                System.out.println(new RpnCalculator().calculate(input.nextLine()));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
