import java.util.Iterator;
import java.util.NoSuchElementException;


public class MyArrayList2<T> implements Iterable<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private T[] data;
    private int size;

    // creates a list to check for 10
    @SuppressWarnings("unchecked")
    public MyArrayList2() {
        // Java does not allow "new T[10]", so we make an Object[] and cast it.
        data = (T[]) new Object[DEFAULT_CAPACITY];
        size = 0;
    }

    //how many items 
    public int size() {
        return size;
    }

    /** Returns true if the list has no items. */
    public boolean isEmpty() {
        return size == 0;
    }

   //adds item to end of list
    public void add(T item) {
        if (size == data.length) {
            resize(data.length * 2); 
        }
        data[size] = item;
        size++;
    }


    
    public void add(int index, T item) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
        if (size == data.length) {
            resize(data.length * 2);
        }
        // prevents overwriting
        for (int i = size; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = item;
        size++;
    }


    
    public T get(int index)
    {
        checkIndex(index);
        
        return data[index];
    }

    public T set(int index, T item) 
    {
        checkIndex(index);
        
        T old = data[index];
        data[index] = item;
        return old;
    }

 
    public T remove(int index) {
        checkIndex(index);
        T removed = data[index];
        for (int i = index; i < size - 1; i++) {
            data[i] = data[i + 1];
        }
        data[size - 1] = null;
        size--;
        return removed;
    }

    
    @SuppressWarnings("unchecked")
    
    private void resize(int newCapacity) {
        T[] bigger = (T[]) new Object[newCapacity];
        for (int i = 0; i < size; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            private int current = 0;

            @Override
            public boolean hasNext() {
                return current < size;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return data[current++];
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            
            sb.append(data[i]);
            if (i < size - 1) {
            
                
                sb.append(", ");
            }
            
        }
        return sb.append("]").toString();
    }
}
