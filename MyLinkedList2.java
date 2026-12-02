import java.util.Iterator;
import java.util.NoSuchElementException;


public class MyLinkedList2<T> implements Iterable<T> {

    /** One "card": the item plus a link to the next card. */
    private static class Node<T> {
        T data;
        Node<T> next;

        Node(T data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node<T> head;
    private Node<T> tail;
    private int size;

    public MyLinkedList2() {
        head = null;
        tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addFirst(T item) {
        Node<T> newNode = new Node<>(item);
        newNode.next = head;
        
        head = newNode;
        if (tail == null) {
            tail = newNode;
        }
        size++;
    }

    public void add(T item) {
        Node<T> newNode = new Node<>(item);
        if (head == null) { 
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode; 
            tail = newNode; 
        }
        size++;
    }

    public void add(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (index == 0) {
            addFirst(item);
            return;
        }
        if (index == size) {
            add(item);
            return;
        }
        Node<T> before = nodeAt(index - 1);
        Node<T> newNode = new Node<>(item);
        newNode.next = before.next;
        before.next = newNode;
        size++;
    }

    public T get(int index) {
        checkIndex(index);
        return nodeAt(index).data;
    }

    public T set(int index, T item) {
        checkIndex(index);
        Node<T> node = nodeAt(index);
        T old = node.data;
        node.data = item;
        return old;
    }

    public T removeFirst() {
        if (head == null) {
            throw new NoSuchElementException("List is empty");
        }
        T removed = head.data;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        size--;
        return removed;
    }

 
    public T remove(int index) {
        checkIndex(index);
        if (index == 0) {
            return removeFirst();
        }
        Node<T> before = nodeAt(index - 1);
        Node<T> target = before.next;
        before.next = target.next;
        if (target == tail) {
            tail = before;
        }
        size--;
        return target.data;
    }

    private Node<T> nodeAt(int index) {
        Node<T> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }

        
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private Node<T> current = head;

            @Override
            public boolean hasNext() {
                return current != null;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                T item = current.data;
                current = current.next;
                return item;
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        Node<T> current = head;
        while (current != null) {
            sb.append(current.data);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        return sb.append("]").toString();
    }


    
}
