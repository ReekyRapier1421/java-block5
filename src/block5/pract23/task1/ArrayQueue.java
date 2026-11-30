package block5.pract23.task1;

import block5.pract23.task2.AbstractQueue;

// Инвариант: 0<=size()<=data.length. Элемент i расположен в (head+i) % data.length.
// Контракты всех публичных операций приведены в интерфейсе Queue.
public class ArrayQueue<E> extends AbstractQueue<E> {
    private Object[] data=new Object[4];
    private int head;

    protected void insertLast(E value) {
        if (size()==data.length) {
            Object[] larger=new Object[data.length * 2];
            for (int i=0; i<size(); i++) {
                larger[i]=data[(head+i) % data.length];
            }
            data=larger;
            head=0;
        }
        data[(head+size()) % data.length]=value;
    }

    @SuppressWarnings("unchecked")
    protected E first() {
        return (E)data[head];
    }

    protected void removeFirst() {
        data[head]=null;
        head=(head+1) % data.length;
    }
}
