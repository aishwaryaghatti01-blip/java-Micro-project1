program part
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
