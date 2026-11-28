package ATLASPROJECT;

public class ArrayRankedSequence<E> implements RankedSequence<E> {
    private Object[] elements;
    private int size;
    private int capacity;

    /**
     * Constructs an empty ArrayRankedSequence with an initial capacity of 10
     */
    public ArrayRankedSequence() {
        this.capacity = 10; 
        this.elements = new Object[capacity];
        this.size = 0;
    }

    /**
     * Increases the capacity of the underlying array when it is full
     */
    private void grow() {
        capacity += 10;
        Object[] newElements = new Object[capacity];
        System.arraycopy(elements, 0, newElements, 0, size);
        elements = newElements;
    }

    

    /**
     * Adds an element to the end of the sequence
     * 
     * @param e the element to add
     */
    public void add(E e) {
        if (size == capacity) {
            grow();
        }
        elements[size] = e;
        size++;
    }

    /**
     * Returns the element at the specified rank
     * 
     * @param r the rank of the element to return
     * @return the element at the specified rank
     */
    @SuppressWarnings("unchecked")
    @Override
    public E elementAtRank(int r) {
        if (r < 0 || r >= size) {
            throw new IndexOutOfBoundsException();
        }
        return (E) elements[r];
    }

    /**
     * Replaces the element at the specified rank with the specified element
     * 
     * @param r the rank of the element to replace
     * @param e the element to be stored at the specified rank
     */
    @Override
    public void replaceAtRank(int r, E e) {
        if (r < 0 || r >= size) {
            throw new IndexOutOfBoundsException();
        }
        elements[r] = e;
    }

    /**
     * Inserts an element at the specified rank
     * 
     * @param r the rank at which the element is to be inserted
     * @param e the element to be inserted
     */
    @Override
    public void insertAtRank(int r, E e) {
        if (r < 0 || r > size) throw new IndexOutOfBoundsException();
        if (size == capacity) grow();

        System.arraycopy(elements, r, elements, r + 1, size - r);
        elements[r] = e;
        size++;
    }   

    /**
     * Deletes the element at the specified rank
     * 
     * @param r the rank of the element to be deleted
     */
    @Override
    public void deleteAtRank(int r) {
        if (r < 0 || r >= size) {
            throw new IndexOutOfBoundsException();
        }
        System.arraycopy(elements, r + 1, elements, r, size - r - 1);
        elements[size - 1] = null; 
        size--;
    }

    /**
     * Returns the number of elements in the sequence
     * 
     * @return number of elements in the sequence
     */
    @Override
    public int getSize() {
        return size;
    }

    /**
     * Returns true if the sequence is empty, false otherwise
     * 
     * @return true if empty
     */
    @Override
    public boolean isEmpty() {
        return size == 0;
    }
    
}