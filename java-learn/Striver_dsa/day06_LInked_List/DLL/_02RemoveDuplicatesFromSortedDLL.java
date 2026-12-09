import org.w3c.dom.Node;

public class _02RemoveDuplicatesFromSortedDLL {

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

    // OPTIMAL APPROACH - Pointer Manipulation
    // Time: O(N), Space: O(1)
    public static Node removeDuplicates(Node head) {

        Node temp = head;

        while (temp != null) {

            Node nextNode = temp.next;

            // Skip all duplicate nodes
            while (nextNode != null && nextNode.val == temp.val) {
                nextNode = nextNode.next;
            }

            // Connect temp to the next unique node
            temp.next = nextNode;

            // Update the backward connection
            if (nextNode != null) {
                nextNode.prev = temp;
            }

            // Move temp to the next unique node
            temp = temp.next;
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

        // Create a sorted doubly linked list
        int[] arr = {1, 1, 2, 2, 2, 3, 4, 4, 5, 5};

        Node head = new Node(arr[0]);
        Node temp = head;

        // Connect nodes in both directions
        for (int i = 1; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);
            temp.next = newNode;
            newNode.prev = temp;
            temp = newNode;
        }

        System.out.println("Original Doubly Linked List:");
        printList(head);

        // Remove duplicate nodes
        head = removeDuplicates(head);

        System.out.println("After Removing Duplicates:");
        printList(head);
    }
}
