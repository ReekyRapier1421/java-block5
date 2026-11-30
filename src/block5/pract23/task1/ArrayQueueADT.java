package block5.pract23.task1;

public class ArrayQueueADT<E> {
    private final ArrayQueue<E> data=new ArrayQueue<>();

    /** value!=null. После вызова value добавлен в конец, размер увеличен на один. */
    public static <E> void enqueue(ArrayQueueADT<E> queue, E value) {
        queue.data.enqueue(value);
    }

    /** Очередь непуста. Возвращает первый элемент, очередь сохранена. */
    public static <E> E element(ArrayQueueADT<E> queue) {
        return queue.data.element();
    }

    /** Очередь непуста. Первый элемент возвращён и удалён, размер уменьшен на один. */
    public static <E> E dequeue(ArrayQueueADT<E> queue) {
        return queue.data.dequeue();
    }

    /** Всегда допустимо. Возвращает число элементов, очередь сохранена. */
    public static <E> int size(ArrayQueueADT<E> queue) {
        return queue.data.size();
    }

    /** Всегда допустимо. Возвращает true при нулевом размере, очередь сохранена. */
    public static <E> boolean isEmpty(ArrayQueueADT<E> queue) {
        return queue.data.isEmpty();
    }

    /** Всегда допустимо. После вызова очередь пуста. */
    public static <E> void clear(ArrayQueueADT<E> queue) {
        queue.data.clear();
    }
}
