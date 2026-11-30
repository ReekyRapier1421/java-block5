package block5.pract24.task2;

public class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        this.age=age;
    }

    public int getAge() {
        return age;
    }

    public String name() {
        return "викторианский стул";
    }
}
