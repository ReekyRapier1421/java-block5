package block5.pract22.task3;

import block5.pract22.task1.RpnCalculator;

public class Test3 {
    public static void main(String[] args) {
        RpnCalculator calculator=new RpnCalculator();
        check(calculator, "2 3 +", 5);
        check(calculator, "2 3 * 4 5 * +", 26);
        check(calculator, "2 3 4 5 6 * + - /", 2.0 / (3-(4+5 * 6)));
        check(calculator, "-3  0.5 *", -1.5);
        for (String invalid : new String[]{null, "", "1 2 + *", "3 0 /", "1 2", "abc", "NaN"}) {
            try {
                calculator.calculate(invalid);
                throw new AssertionError("ожидалась ошибка"+invalid);
            } catch (IllegalArgumentException expected) {
                System.out.println(expected.getMessage());
            }
        }
        check(calculator, "9", 9);
        System.out.println("проверки пройдены");
    }
    
    private static void check(RpnCalculator calculator, String input, double expected) {
        if (calculator.calculate(input)!=expected) {
            throw new AssertionError(input);
        }
    }
}
