package block5.pract24.task2;

public class Client {
    private Chair chair;

    public void setChair(Chair chair) {
        this.chair=chair;
    }

    public void sit() {
        if (chair==null) {
            System.out.println("сначала выберите стул");
            return;
        }
        System.out.println("клиент сел на "+chair.name());
    }

    public void Sit(Chair chair) {
        setChair(chair);
        sit();
    }
}
