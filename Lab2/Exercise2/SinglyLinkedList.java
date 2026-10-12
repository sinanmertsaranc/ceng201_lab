/**
 * SinglyLinkedList.java
 *
 * Represents a singly linked list.
 *
 * Your Name:        Sinan Mert Saranç
 * Your Student ID:  250446002
 * Your Date:        12.10.2026
 */
package Exercise2;

public class SinglyLinkedList {

    // Instance variable
    private Node head;

    // Constructor
    public SinglyLinkedList() {
        head = null;
    }

    // Add a node to the end of the list
    public void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
    }

    // Display the linked list
    public void display() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " --> ");
            current = current.next;
        }
        System.out.println("NULL");
    }

    // Delete the middle node
    public void deleteMiddle() {
        if (head == null) {
            return;
        }

        // Only one node case
        if (head.next == null) {
            head = null;
            return;
        }

        // Step 1: Count the total number of nodes
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }

        // Step 2: Find the node before the middle node
        int middleIndex = count / 2;
        Node prev = head;
        for (int i = 0; i < middleIndex - 1; i++) {
            prev = prev.next;
        }

        // Skip the middle node
        prev.next = prev.next.next;
    }

    // Get the head
    public Node getHead() {
        return head;
    }
}