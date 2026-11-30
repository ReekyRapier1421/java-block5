package block5.pract23.task1;

import java.util.NoSuchElementException;

public class Test1 {
    public static void main(String[] args) {
        checkModule();
        checkADT();
        checkClass();
        System.out.println("проверки очередей пройдены");
    }

    private static void require(boolean condition) {
        if (!condition) {
            throw new AssertionError("ошибка очереди");
        }
    }

    private static void checkModule() {
        ArrayQueueModule.clear();
        for (int i=0; i<4; i++) {
            ArrayQueueModule.enqueue(i);
        }
        for (int i=0; i<2; i++) {
            require(ArrayQueueModule.dequeue().equals(i));
        }
        for (int i=4; i<8; i++) {
            ArrayQueueModule.enqueue(i);
        }
        require(ArrayQueueModule.size()==6);
        for (int i=2; i<8; i++) {
            require(ArrayQueueModule.element().equals(i));
            require(ArrayQueueModule.dequeue().equals(i));
        }
        require(ArrayQueueModule.isEmpty());
        try {
            ArrayQueueModule.dequeue();
            throw new AssertionError("ожидалась пустая очередь");
        } catch (NoSuchElementException expected) {
            require(ArrayQueueModule.isEmpty());
        }
        ArrayQueueModule.enqueue(9);
        ArrayQueueModule.clear();
        require(ArrayQueueModule.isEmpty());
    }

    private static void checkADT() {
        ArrayQueueADT<Integer> queue=new ArrayQueueADT<>();
        ArrayQueueADT.clear(queue);
        for (int i=0; i<4; i++) {
            ArrayQueueADT.enqueue(queue, i);
        }
        for (int i=0; i<2; i++) {
            require(ArrayQueueADT.dequeue(queue).equals(i));
        }
        for (int i=4; i<8; i++) {
            ArrayQueueADT.enqueue(queue, i);
        }
        require(ArrayQueueADT.size(queue)==6);
        for (int i=2; i<8; i++) {
            require(ArrayQueueADT.element(queue).equals(i));
            require(ArrayQueueADT.dequeue(queue).equals(i));
        }
        require(ArrayQueueADT.isEmpty(queue));
        try {
            ArrayQueueADT.dequeue(queue);
            throw new AssertionError("ожидалась пустая очередь");
        } catch (NoSuchElementException expected) {
            require(ArrayQueueADT.isEmpty(queue));
        }
        ArrayQueueADT.enqueue(queue, 9);
        ArrayQueueADT.clear(queue);
        require(ArrayQueueADT.isEmpty(queue));
    }

    private static void checkClass() {
        ArrayQueue<Integer> queue=new ArrayQueue<>();
        queue.clear();
        for (int i=0; i<4; i++) {
            queue.enqueue(i);
        }
        for (int i=0; i<2; i++) {
            require(queue.dequeue().equals(i));
        }
        for (int i=4; i<8; i++) {
            queue.enqueue(i);
        }
        require(queue.size()==6);
        for (int i=2; i<8; i++) {
            require(queue.element().equals(i));
            require(queue.dequeue().equals(i));
        }
        require(queue.isEmpty());
        try {
            queue.dequeue();
            throw new AssertionError("ожидалась пустая очередь");
        } catch (NoSuchElementException expected) {
            require(queue.isEmpty());
        }
        queue.enqueue(9);
        queue.clear();
        require(queue.isEmpty());
    }
}
