package block5.pract23.task1;

public class ArrayQueueADT<E> {
    private final ArrayQueue<E> data=new ArrayQueue<>();

    public static <E> void enqueue(ArrayQueueADT<E> queue, E value) {
        queue.data.enqueue(value);
    }

    public static <E> E element(ArrayQueueADT<E> queue) {
        return queue.data.element();
    }

    public static <E> E dequeue(ArrayQueueADT<E> queue) {
        return queue.data.dequeue();
    }

    public static <E> int size(ArrayQueueADT<E> queue) {
        return queue.data.size();
    }

    public static <E> boolean isEmpty(ArrayQueueADT<E> queue) {
        return queue.data.isEmpty();
    }

    public static <E> void clear(ArrayQueueADT<E> queue) {
        queue.data.clear();
    }
}
