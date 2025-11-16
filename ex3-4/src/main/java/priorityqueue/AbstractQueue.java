package priorityqueue;

public interface AbstractQueue<E> {
    public boolean empty(); // O(1)

    public boolean push(E e); // O(logN)

    public E top(); // O(1)

    public void pop(); // O(logN)

    public boolean contains(E e); // O(1)

    public boolean remove(E e); // O(logN)
}
