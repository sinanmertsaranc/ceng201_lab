/**
 * MiddleNodeDemo.java
 *
 * Tests the singly linked list and findMiddle() method.
 *
 * Name:        Sinan Mert Saranç
 * Student ID:  250446002
 * Date:        12.10.2026
 */
package Exercise1;

public class MiddleNodeDemo {

    public static void main(String[] args) {

        System.out.println("=== Find Middle Node Demo ===");
        System.out.println();

        // Test 1: Odd number of nodes
        SinglyLinkedList list1 = new SinglyLinkedList();
        list1.add(1);
        list1.add(2);
        list1.add(3);
        list1.add(4);
        list1.add(5);

        System.out.println("List 1:");
        list1.display();
        Node mid1 = list1.findMiddle();
        System.out.println("Middle Node: " + (mid1 != null ? mid1.data : "NULL"));
        System.out.println();

        // Test 2: Even number of nodes
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.add(10);
        list2.add(20);
        list2.add(30);
        list2.add(40);
        list2.add(50);
        list2.add(60);

        System.out.println("List 2:");
        list2.display();
        Node mid2 = list2.findMiddle();
        System.out.println("Middle Node: " + (mid2 != null ? mid2.data : "NULL"));
        System.out.println();
    }
}