package block5.pract23.task2;

public class LinkedQueue<E> extends AbstractQueue<E> {
    private static class Node<E> {
        final E value;
        Node<E> next;

        Node(E value) {
            this.value=value;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    protected void insertLast(E value) {
        Node<E> node=new Node<>(value);
        if (tail==null) {
            head=node;
        } else {
            tail.next=node;
        }
        tail=node;
    }

    protected E first() {
        return head.value;
    }

    protected void removeFirst() {
        head=head.next;
        if (head==null) {
            tail=null;
        }
    }
}
