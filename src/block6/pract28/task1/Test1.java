package block6.pract28.task1;

import java.util.HashSet;
import java.util.List;
import java.util.TreeSet;

public class Test1 {
    public static void main(String[] args) {
        HashSet<Integer> numbers=new HashSet<>(List.of(5, 2, 1, 2));
        TreeSet<Integer> sorted=new TreeSet<>(numbers);
        System.out.println(sorted);
    }
}
