package block5.pract23.task2;

import block5.pract23.task1.ArrayQueue;

public class Test2 {
    public static void main(String[] args) {
        check(new ArrayQueue<>());
        check(new LinkedQueue<>());
        System.out.println("обе очереди работают");
    }

    private static void check(Queue<Integer> queue) {
        queue.enqueue(1);
        queue.enqueue(2);
        if (queue.dequeue()!=1 || queue.element()!=2 || queue.size()!=1) {
            throw new AssertionError("нарушен порядок очереди");
        }
        queue.clear();
        queue.enqueue(3);
        if (queue.dequeue()!=3 || !queue.isEmpty()) {
            throw new AssertionError("ошибка после очистки");
        }
    }
}
