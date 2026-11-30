/**
 * Queue.java
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        30.11.2026
 */
public class Queue {
    private Node front;
    private Node rear;

    public Queue() {
        front = null;
        rear = null;
    }

    // Step 1: Implement enqueue().
    public void enqueue(int value) {
        Node newNode = new Node(value);
        if (isEmpty()) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    // Step 2: Implement dequeue().
    public int dequeue() {
        if (isEmpty()) {
            return -1;
        }
        int removedValue = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        return removedValue;
    }

    // Step 3: Implement isEmpty().
    public boolean isEmpty() {
        return front == null;
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Empty");
            return;
        }

        Node current = front;

        while (current != null) {
            System.out.print(current.data);

            if (current.next != null) {
                System.out.print(" -> ");
            }

            current = current.next;
        }

        System.out.println();
    }
}