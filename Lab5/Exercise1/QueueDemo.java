/**
 * QueueDemo.java
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        20.11.2026
 */
public class QueueDemo {

    public static void main(String[] args) {

        String[] students = {
                "Ali", "Ayse", "Mehmet", "Zeynep", "Ahmet",
                "Elif", "Mustafa", "Fatma", "Can", "Ece",
                "Burak", "Deniz", "Emre", "Selin", "Mert",
                "Ceren", "Kerem", "Dilan", "Onur", "Seda"
        };

        Queue<String> queue = new Queue<>(10);

        for (int i = 0; i < 10; i++) {
            queue.enqueue(students[i]);
        }

        System.out.println("Original Queue: " + queue);
        System.out.println("Queue Size: " + queue.size());
        System.out.println("First Student: " + queue.peek());
        System.out.println();

        System.out.println("Removing three students:");
        for (int i = 0; i < 3; i++) {
            System.out.println("Removed: " + queue.dequeue());
        }
        System.out.println();

        System.out.println("Queue After Removal: " + queue);
        System.out.println("Final Queue Size: " + queue.size());

        /*
         * ANSWER TO QUESTION:
         * Even though 3 elements were dequeued and 3 slots at the beginning of the array (indices 0, 1, 2) are empty,
         * in a linear (non-circular) array implementation 'rear' has already reached the last index (9).
         * Incrementing 'rear' causes an ArrayIndexOutOfBoundsException (or overflows the array bounds).
         * Solution: Use a Circular Queue with modulo arithmetic: rear = (rear + 1) % items.length;
         */
    }
}