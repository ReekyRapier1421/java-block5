package block6.pract28.task3;

import block6.pract27.task1.hashtab;

public class Test3 {
    public static void main(String[] args) {
        hashtab<Double, String> table=new hashtab<>();
        table.hashtabAdd(1.5, "первое");
        table.hashtabAdd(2.75, "второе");
        System.out.println(table.hashtabLookup(2.75));
    }
}
