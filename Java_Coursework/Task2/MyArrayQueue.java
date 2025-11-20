import java.util.Arrays;

// Implementing an abstract Circular queue using an array
public class MyArrayQueue {

    // An array to hold the items in the queue, which can hold any type of object
    protected Object[] queue;

    // Index of the item at the front of the queue
    protected int front;

    // Index of the item at the tail of the queue
    protected int rear;

    // Number of elements currently in the queue
    protected int numElements;

    // Default intial capacity of the queue
    protected static final int defaultCapacity = 10;
    
    // Constructor: Sets up an empty queue of the specified intial capacity
    public MyArrayQueue(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Capacity must be greater than or equal to 1");
        }
        queue = new Object[capacity]; 
        front = 0; 
        numElements = 0; 
    }

    // Check if the queue is empty
    // If empty it returns true, false otherwise
    public boolean isEmpty() {
        return numElements == 0; 
    }

    // Check if queue is full
    // If full return true, false otherwise
    public boolean isFull() {
        return numElements == queue.length;
    }

    /** Adds and element to the tail of the queue
     * First checks if queue is full, and if so, doubles the size of it
     * Newly resized queue moves front element to index 0, and all other elements accordingly
     */
    public void enqueue(Object theElement) {
        if (this.isFull()) {
            Object[] newQueue = new Object[queue.length*2] ;

            // Copy elements to the new array, starting from the front
            for (int i = 0; i<numElements; i++) {
                newQueue[i] = queue[(front + i) % queue.length];
            }

            // Update queue reference and reset front
            queue = newQueue;
            front = 0;
        } else {
            rear = (front + numElements) % queue.length;
            queue[rear] = theElement;
            numElements ++;
        }
    }

    /** Removes an element from the head of the queue and returns it
     * Checks whether queue is empty, and if so throws an IllegalStateException
     */
    public Object dequeue() throws IllegalStateException {
        if (isEmpty()) {
            throw new IllegalStateException("The Queue is empty");
        }

        // Get element at the front of the queue
        Object removedItem = queue[front];

        // Clear the reference and move the front
        queue[front] = null;
        front = (front + 1) % queue.length;
        numElements -- ;

        return removedItem;
    }

    // Returns the queue as a String, for later printing
    public String toString() {
        return Arrays.toString(queue);
    }
    
    // Main method used to simply test the queue
    public static void main(String[] args) {
        MyArrayQueue q = new MyArrayQueue(3);
        System.out.println(q.toString());

        System.out.println("ENQUEUE");
        q.enqueue("a");
        System.out.println(q.toString());

        System.out.println("ENQUEUE");
        q.enqueue("b");
        System.out.println(q.toString());

        System.out.println("ENQUEUE");
        q.enqueue("c");
        System.out.println(q.toString());

        // should remove a
        System.out.println("DEQUEUE");
        System.out.println(q.dequeue());
        System.out.println(q.toString());

        // d should end up looping around to space vacated by a
        System.out.println("ENQUEUE");
        q.enqueue("d");
        System.out.println(q.toString());

        // this should double size of queue
        System.out.println("ENQUEUE");
        q.enqueue("e");
        System.out.println(q.toString());

        System.out.println("ENQUEUE");
        q.enqueue("f");
        System.out.println(q.toString());

        System.out.println("ENQUEUE");
        q.enqueue("g");
        System.out.println(q.toString());

        // remove b
        System.out.println("DEQUEUE");
        System.out.println(q.dequeue());
        System.out.println(q.toString());

        // remove c
        System.out.println("DEQUEUE");
        System.out.println(q.dequeue());
        System.out.println(q.toString());

        // should loop round to space vacated by b
        System.out.println("ENQUEUE");
        q.enqueue("h");
        System.out.println(q.toString());

        // empty queue
        while (!q.isEmpty()) {
            System.out.println("DEQUEUE");
            System.out.println(q.dequeue());
            System.out.println(q.toString());
        }

        try {
            // try to remove from empty queue
            System.out.println("DEQUEUE");
            System.out.println(q.dequeue());
            System.out.println(q.toString());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
            System.out.println(q.toString());
        }
    }

}