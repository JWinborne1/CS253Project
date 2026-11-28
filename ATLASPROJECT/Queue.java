package ATLASPROJECT;

public interface Queue<E> {
    public void enqueue(E e);

    public E dequeue();

    public E peek();

    public boolean isEmpty();

    public int getSize();
    
}
