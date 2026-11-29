/**
 * Implements a generic queue.
 * 
 * @author Aivin Le
 * @version Modified November 29th, 2026.
 */
public class Queue<E> implements QueueInterface<E>
{
    private class Node<E>
    {
        private E value;
        private Node<E> next;
        private Node<E> previous;

        public Node(E value, Node<E> next)
        {
            this.value = value;
            this.next = next;
            this.previous = null;
        }
    }

    private Node<E> head;
    private Node<E> tail;

    public Queue()
    {
        head = null;
        tail = null;
    }
    
    /**
     * Adds an element to the end of the queue.
     * 
     * @param element the element to add to the end of the queue.
     */
    public void enqueue(E element) {
        if(head == null) {
            head = new Node(element, null);
            tail = head;
        } else{
            tail.next = new Node(element, null);
            tail.next.previous = tail;
            tail = tail.next;
        }
    }
    
    /**
     * Returns the element at the front of the queue without removing it.
     * 
     * @return element at the front of the queue.
     */
    public E getFront() {
        if(head != null) return head.value;
        return null;
    }
    
    /**
     * Returns true if there are no elements in the queue and false otherwise.
     * 
     * @return true if there are no elements in the queue and false otherwise.
     */
    public boolean isEmpty() {
        return (head == null);
    }
    
    /**
     * Removes all elements from the queue.
     */
    public void clear() {
        head = null;
        tail = null;
    }
    
    /**
     * Removes and returns the element from the front of the queue.
     * 
     * @return the element from the front of the queue.
     */
    public E dequeue() {
        E element = null;
        if(head != null) {
            element = head.value;
            head = head.next;
            if(head == null) {
                tail = null;
            }
        }
        return element;
    }
    
    /**
     * Returns a String representing the contents of the queue, separated by a single space. 
     * If the queue is empty, returns the empty string.
     * 
     * @returns a String representing the contents of the queue, separated by a single space. 
     */
    public String toString() {
        StringBuffer sb = new StringBuffer();
        Node finger = head;
        if(finger != null) {
            sb.append(finger.value);
            finger = finger.next;
        }
        while(finger != null) {
            sb.append(" ");
            sb.append(finger.value);
            finger = finger.next;
        }
        return sb.toString();
    }
}
