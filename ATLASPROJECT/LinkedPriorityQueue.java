package ATLASPROJECT;

import java.util.Comparator;
public class LinkedPriorityQueue<E> implements Queue<E> {

    private class Node<E> {
        E data;
        Node<E> next;

        public Node(E data) {
            this.data = data;
            this.next = null;
        }
    }

    Node<E> head = null;;
    private int size;
    private final Comparator<? super E> c;

    /**
     * Constructs an empty LinkedPriorityQueue with the specified comparator
     * 
     * @param c
     */
    public LinkedPriorityQueue(Comparator<? super E> c) {
        this.c = c;
        this.size = 0;
    }

    /**
     * Adds an element to the priority queue in sorted order based on the comparator.
     * Repeated elements follow FIFO
     * 
     * @param e the element to add
     */
    @Override
    public void enqueue(E e) {
        Node<E> node = new Node<>(e);

        // Empety or higher priority than head
        if (head == null || c.compare(e, head.data) < 0) {
            node.next = head;
            head = node;
        } else { // Find positions to insert
            Node<E> cur = head;
            while (cur.next != null && c.compare(cur.next.data, e) <= 0) { // Equals priority use FIFO
                cur = cur.next;
            }
            node.next = cur.next;
            cur.next = node;
        }
        size++;
    }

    /**
     * Removes and returns the element with the highest priority from the queue.
     * 
     * @return the element with the highest priority, or null if the queue is empty
     */
    @Override
    public E dequeue() {
       if (head == null) return null;
        E data = head.data;
        head = head.next;
        size--;
        return data;
    }

    /**
     * Returns the element with the highest priority without removing it from the queue.
     * 
     * @return the element with the highest priority, or null if the queue is empty
     */
    @Override
    public E peek() {
        if(head == null) return null;
        return head.data;
    }

    /**
     * Checks if the queue is empty.
     * 
     * @return true if the queue is empty, false otherwise
     */
    @Override
    public boolean isEmpty() {
        return head == null;
    }

    /**
     * Returns the number of elements in the queue.
     * 
     * @return number of elements in the queue
     */
    @Override
    public int getSize() {
        return size;
    }
        
    
    
}
