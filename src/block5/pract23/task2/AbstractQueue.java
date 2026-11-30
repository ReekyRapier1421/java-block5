package block5.pract23.task2;

import java.util.NoSuchElementException;
import java.util.Objects;

public abstract class AbstractQueue<E> implements Queue<E> {
    private int size;

    public final void enqueue(E value) {
        insertLast(Objects.requireNonNull(value));
        size++;
    }

    public final E element() {
        if (isEmpty()) {
            throw new NoSuchElementException("очередь пуста");
        }
        return first();
    }

    public final E dequeue() {
        E result=element();
        removeFirst();
        size--;
        return result;
    }

    public final void clear() {
        while (!isEmpty()) {
            dequeue();
        }
    }

    public final int size() {
        return size;
    }

    public final boolean isEmpty() {
        return size==0;
    }

    protected abstract void insertLast(E value);
    protected abstract E first();
    protected abstract void removeFirst();
}
