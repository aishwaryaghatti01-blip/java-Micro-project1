details about code how works
Name :Aishwarya Virupakshappa Ghatti
USN :2BL25CS010, 3RD SEM

## How the Code Works

This project implements a **Singly Linked List using an Inner Node Class in Java**. A linked list is a linear data structure in which elements are stored in separate nodes. Each node contains data and a reference to the next node.

### 1. Node Class
The `Node` class is created inside the `LinkedList` class, so it is called an inner class. Each node contains two parts:
- `data`: Stores the integer value.
- `next`: Stores the reference to the next node.

The constructor initializes the node with a value and sets `next` to `null`.

### 2. Head Reference
The `head` variable points to the first node of the linked list. Initially, it is set to `null`, which means the list is empty.

### 3. Insert Operation
The `insert()` method adds a new node at the end of the linked list.
- A new node is created with the given value.
- If the list is empty, the new node becomes the head.
- Otherwise, the program traverses the list until it reaches the last node.
- The new node is connected to the last node.

### 4. Display Operation
The `display()` method displays all the elements in the linked list.
- It starts from the head node.
- It visits each node using the `next` reference.
- It prints the data of every node.
- The traversal stops when the reference becomes `null`.

### 5. Delete Operation
The `delete()` method removes a node containing the specified value.
- It first checks whether the list is empty.
- If the first node contains the required value, the head is updated.
- Otherwise, it searches for the required node.
- The previous node is connected to the next node, removing the selected node from the list.

### 6. Search Operation
The `search()` method checks whether a particular element is present in the linked list.
- It starts searching from the head.
- It compares each node's data with the given value.
- If the value is found, its position is displayed.
- If the value is not found, an appropriate message is displayed.

### 7. Switch Statement
The switch statement provides a menu-driven interface. The user can select an operation such as Insert, Display, Delete, Search or Exit.

### 8. Do-While Loop
The do-while loop repeatedly displays the menu and accepts the user's choice. It continues until the user selects the Exit option.

### Concepts Demonstrated
- Inner Classes
- Constructors
- Object Creation
- Object References
- Linked List Operations
- Loops and Conditional Statements
- Switch Statement

### Conclusion
This project demonstrates the implementation of a singly linked list using an inner class in Java. It helps understand how nodes are created, connected and managed dynamically, along with basic linked list operations such as insertion, deletion, searching and displaying elements.
