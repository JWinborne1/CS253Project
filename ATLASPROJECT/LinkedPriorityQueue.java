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

    public LinkedPriorityQueue(Comparator<? super E> c) {
        this.c = c;
        this.size = 0;
    }

    @Override
    public void enqueue(E e) {
        Node<E> node = new Node<>(e);

        // new element beats the head (or list is empty)
        if (head == null || c.compare(e, head.data) < 0) {
            node.next = head;
            head = node;
        } else {
            Node<E> cur = head;
            // <= 0 keeps equal-priority elements first-in, first-out
            while (cur.next != null && c.compare(cur.next.data, e) <= 0) {
                cur = cur.next;
            }
            node.next = cur.next;
            cur.next = node;
        }
        size++;
    }

    @Override
    public E dequeue() {
       if (head == null) return null;
        E data = head.data;
        head = head.next;
        size--;
        return data;
    }

    @Override
    public E peek() {
        if(head == null) return null;
        return head.data;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }

    @Override
    public int getSize() {
        return size;
    }
        
    
    
}
