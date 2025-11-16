package priorityqueue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;

public class PriorityQueue<E> implements AbstractQueue<E> {
    private final ArrayList<E> heap;
    private final HashMap<E, Integer> positions;
    private final Comparator<E> comparator;

    public PriorityQueue(Comparator<E> comparator) {
        if (comparator == null) {
            throw new IllegalArgumentException("Comparator cannot be null");
        }
        this.heap = new ArrayList<>();
        this.positions = new HashMap<>();
        this.comparator = comparator;
    }

    public boolean empty() {
        return heap.isEmpty();
    }

    public boolean push(E e) {
        if (e == null || positions.containsKey(e))
            return false;
        heap.add(e);
        int index = heap.size() - 1;
        positions.put(e, index);
        heapifyUp(index);
        return true;
    }

    public E top() {
        if (empty())
            return null;
        return heap.get(0);
    }

    public boolean contains(E e) {
        return positions.containsKey(e);
    }

    public boolean remove(E e) {
        if (!contains(e))
            return false;
        int index = positions.get(e);

        // Se è l'ultimo elemento, rimuovilo e basta
        if (index == heap.size() - 1) {
            heap.remove(index);
            positions.remove(e);
            return true;
        }

        // Altrimenti, sostituisci con l'ultimo elemento
        E lastElement = heap.remove(heap.size() - 1);
        heap.set(index, lastElement);
        positions.remove(e);
        positions.put(lastElement, index);

        // Determina se è necessario fare heapifyUp o heapifyDown
        if (index > 0 && comparator.compare(lastElement, heap.get((index - 1) / 2)) < 0) {
            heapifyUp(index);
        } else {
            heapifyDown(index);
        }

        return true;
    }

    public void pop() {
        if (empty())
            return;

        E root = heap.get(0);
        positions.remove(root);

        if (heap.size() == 1) {
            heap.remove(0);
            return;
        }

        E lastElement = heap.remove(heap.size() - 1);
        heap.set(0, lastElement);
        positions.put(lastElement, 0);

        heapifyDown(0);
    }

    // Metodo per far "salire" un elemento nell'heap
    private void heapifyUp(int index) {
        if (index == 0)
            return; // Già alla radice

        int parentIndex = (index - 1) / 2;
        if (comparator.compare(heap.get(index), heap.get(parentIndex)) < 0) {
            swap(index, parentIndex);
            heapifyUp(parentIndex);
        }
    }

    // Metodo per far "scendere" un elemento nell'heap
    private void heapifyDown(int index) {
        int size = heap.size();
        int leftChildIndex = 2 * index + 1;
        int rightChildIndex = 2 * index + 2;
        int smallestIndex = index;

        // Trova il figlio più piccolo
        if (leftChildIndex < size &&
                comparator.compare(heap.get(leftChildIndex), heap.get(smallestIndex)) < 0) {
            smallestIndex = leftChildIndex;
        }

        if (rightChildIndex < size &&
                comparator.compare(heap.get(rightChildIndex), heap.get(smallestIndex)) < 0) {
            smallestIndex = rightChildIndex;
        }

        // Se uno dei figli è più piccolo, scambia e continua
        if (smallestIndex != index) {
            swap(index, smallestIndex);
            heapifyDown(smallestIndex);
        }
    }

    private void swap(int i, int j) {
        if (i == j)
            return;

        E temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);

        // Aggiorna le posizioni nella mappa
        positions.put(heap.get(i), i);
        positions.put(heap.get(j), j);
    }
}