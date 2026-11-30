/**
 * ReverseQueueDemo.java
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        30.11.2026
 */
public class ReverseQueueDemo {

    // Step 5: Implement the recursive method.
    public static void reverseQueue(Queue queue1, Queue queue2) {
        // Base case: If queue1 is empty, stop recursion.
        if (queue1.isEmpty()) {
            return;
        }

        // Remove the front element from queue1.
        int value = queue1.dequeue();

        // Recursive call: Process the remaining elements.
        reverseQueue(queue1, queue2);

        // After recursion returns, insert the removed element into queue2.
        queue2.enqueue(value);
    }

    public static void main(String[] args) {

        Queue queue1 = new Queue();
        Queue queue2 = new Queue();

        // Step 6: Insert values into queue1.
        queue1.enqueue(10);
        queue1.enqueue(20);
        queue1.enqueue(30);
        queue1.enqueue(40);
        queue1.enqueue(50);

        System.out.println("Original Queue:");
        queue1.display();

        // Step 7: Call the recursive method.
        reverseQueue(queue1, queue2);

        System.out.println("\nReversed Queue:");
        queue2.display();
    }
}