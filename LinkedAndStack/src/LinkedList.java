public class LinkedList {
    Node head;

    public LinkedList() {
        this.head = null;
    }

    public void addFirst(int data) {
        Node newNode = new Node(data);

        newNode.next = this.head;

        this.head = newNode;
    }

    public void displayList() {
        System.out.print("List (head -> tail): ");
        Node current = this.head;

        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    public int removeFirst() {
        // Check if the list is empty
        if (head == null) {
            throw new RuntimeException("Cannot remove from an empty list.");
        }
        // 1. Store the data of the head node
        int data = this.head.data;

        // 2. Move the head pointer to the next node
        this.head = this.head.next;

        // 3. Return the stored data
        return data;
    }
}