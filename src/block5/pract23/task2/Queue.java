package block5.pract23.task2;

public interface Queue<E> {
    void enqueue(E value);

    E element();

    E dequeue();

    int size();

    boolean isEmpty();

    void clear();
}
