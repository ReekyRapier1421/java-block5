package block6.pract28.task2;

import java.util.HashMap;
import java.util.Map;

public class Names {
    public static HashMap<String, String> createMap() {
        HashMap<String, String> people=new HashMap<>();
        people.put("первый", "леонид");
        people.put("второй", "диниска");
        people.put("четвертый", "эдмон");
        people.put("четвертый", "эдмон");
        people.put("пятый", "федя");
        people.put("Соколов", "леня");
        people.put("четвертый", "леонид");
        people.put("седьмой", "макс");
        people.put("восьмой", "Денис");
        people.put("девятый", "максимка");
        return people;
    }

    public static int getSameFirstNameCount(Map<String, String> people) {
        return countRepeated(people.values());
    }

    public static int getSameLastNameCount(Map<String, String> people) {
        return countRepeated(people.keySet());
    }

    private static int countRepeated(Iterable<String> names) {
        HashMap<String, Integer> counts=new HashMap<>();
        for (String name : names) {
            counts.merge(name, 1, Integer::sum);
        }
        int total=0;
        for (int count : counts.values()) {
            if (count>1) {
                total+=count;
            }
        }
        return total;
    }

    public static void main(String[] args) {
        HashMap<String, String> people=createMap();
        if (people.size()!=10 || getSameFirstNameCount(people)!=4 || getSameLastNameCount(people)!=0) {
            throw new AssertionError();
        }
    }
}
