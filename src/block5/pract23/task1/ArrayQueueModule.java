package block5.pract23.task1;

public class ArrayQueueModule {
    private static final ArrayQueue<Object> data=new ArrayQueue<>();

    private ArrayQueueModule() {
    }

    /** value!=null. После вызова value добавлен в конец, размер увеличен на один. */
    public static void enqueue(Object value) {
        data.enqueue(value);
    }

    /** Очередь непуста. Возвращает первый элемент, очередь сохранена. */
    public static Object element() {
        return data.element();
    }

    /** Очередь непуста. Первый элемент возвращён и удалён, размер уменьшен на один. */
    public static Object dequeue() {
        return data.dequeue();
    }

    /** Всегда допустимо. Возвращает число элементов, очередь сохранена. */
    public static int size() {
        return data.size();
    }

    /** Всегда допустимо. Возвращает true при нулевом размере, очередь сохранена. */
    public static boolean isEmpty() {
        return data.isEmpty();
    }

    /** Всегда допустимо. После вызова очередь пуста. */
    public static void clear() {
        data.clear();
    }
}
