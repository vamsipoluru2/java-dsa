public class _01DeleteAllOccurrencesOfKey {

    // Doubly Linked List Node structure
    static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.prev = null;
        }
    }

    // OPTIMAL APPROACH - Pointer Manipulation  Time: O(N), Space: O(1)
    public static Node deleteAllOccurrences(Node head, int key) {

        Node temp = head;

        while (temp != null) {

            // Check whether the current node contains the key
            if (temp.val == key) {

                // Edge case: Deleting the head node
                if (temp == head) {
                    head = head.next;
                }

                // Store previous and next nodes
                Node prevNode = temp.prev;
                Node nextNode = temp.next;
                // Connect next node to previous node
                if (nextNode != null) {
                    nextNode.prev = prevNode;
                }
                // Connect previous node to next node
                if (prevNode != null) {
                    prevNode.next = nextNode;
                }
                // Move to the next node
                temp = nextNode;
            } else {
                temp = temp.next;
            }
        }
        return head;
    }
    // Method to print the doubly linked list
    public static void printList(Node head) {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.val + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // Create a doubly linked list
        int[] arr = {10, 4, 10, 5, 10, 10, 6, 10};
        Node head = new Node(arr[0]);
        Node temp = head;
        // Connect nodes in both directions
        for (int i = 1; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }
        int key = 10;
        System.out.println("Original Doubly Linked List:");
        printList(head);
        // Delete all occurrences of the key
        head = deleteAllOccurrences(head, key);

        System.out.println("After Deleting All Occurrences:");
        printList(head);
    }
}