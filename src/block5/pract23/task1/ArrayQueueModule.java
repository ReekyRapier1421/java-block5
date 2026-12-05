package block5.pract23.task1;

public class ArrayQueueModule {
    private static final ArrayQueue<Object> data=new ArrayQueue<>();

    private ArrayQueueModule() {
    }

    public static void enqueue(Object value) {
        data.enqueue(value);
    }

    public static Object element() {
        return data.element();
    }

    public static Object dequeue() {
        return data.dequeue();
    }

    public static int size() {
        return data.size();
    }

    public static boolean isEmpty() {
        return data.isEmpty();
    }

    public static void clear() {
        data.clear();
    }
}
