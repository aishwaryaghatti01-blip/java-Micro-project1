# java-Micro-project1
java linked loop program
 
import java.util.Scanner;

class LinkedList {

    // Inner Node class
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            next = null;
        }
    }

    Node head = null;

    // Insert node at the end
    void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;

            while (temp.next != null) {
                temp = temp.next;
            }

            temp.next = newNode;
        }

        System.out.println(data + " inserted successfully.");
    }

    // Display linked list
    void display() {
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }

        Node temp = head;

        System.out.print("Linked List: ");

        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // Delete node by value
    void delete(int key) {
        if (head == null) {
            System.out.println("Linked List is empty.");
            return;
        }

        if (head.data == key) {
            head = head.next;
            System.out.println(key + " deleted successfully.");
            return;
        }

        Node temp = head;

        while (temp.next != null &&
               temp.next.data != key) {
            temp = temp.next;
        }

        if (temp.next == null) {
            System.out.println("Element not found.");
        } else {
            temp.next = temp.next.next;
            System.out.println(key + " deleted successfully.");
        }
    }

    // Search element
    void search(int key) {
        Node temp = head;
        int position = 1;

        while (temp != null) {
            if (temp.data == key) {
                System.out.println(
                    key + " found at position " + position
                );
                return;
            }

            temp = temp.next;
            position++;
        }

        System.out.println("Element not found.");
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        LinkedList list = new LinkedList();

        int choice, data;

        do {
            System.out.println("\n===== LINKED LIST WITH INNER NODE =====");
            System.out.println("1. Insert");
            System.out.println("2. Display");
            System.out.println("3. Delete");
            System.out.println("4. Search");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter data: ");
                    data = sc.nextInt();
                    list.insert(data);
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    System.out.print("Enter element to delete: ");
                    data = sc.nextInt();
                    list.delete(data);
                    break;

                case 4:
                    System.out.print("Enter element to search: ");
                    data = sc.nextInt();
                    list.search(data);
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 5);

        sc.close();
    }
}
