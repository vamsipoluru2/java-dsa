import java.util.ArrayList;
import java.util.Collections;

public class _05FlattenOfLL {
     // Linked List Node structure
    static class Node {
        int val;
        Node next;
        Node child;

        Node(int val) {
            this.val = val;
            this.next = null;
            this.child = null;
        }
    }

    // APPROACH 1: Brute Force - Using ArrayLis Time: O(N log N), Space: O(N)
    public static Node flattenBrute(Node head) {

        ArrayList<Integer> arr = new ArrayList<>();
        Node temp = head;

        // Traverse the main linked list
        while (temp != null) {
            Node t2 = temp;

            // Traverse each vertical child linked list
            while (t2 != null) {
                arr.add(t2.val);
                t2 = t2.child;
            }
            temp = temp.next;
        }
        // Sort all the collected values
        Collections.sort(arr);
        // Convert sorted array into vertical linked list
        return convertArrToLL(arr);
    }


    // Helper function to convert array into vertical LL
    public static Node convertArrToLL(ArrayList<Integer> arr) {
        if (arr.isEmpty()) {
            return null;
        }
        Node head = new Node(arr.get(0));
        Node temp = head;
        // Create nodes and connect using child pointers
        for (int i = 1; i < arr.size(); i++) {
            temp.child = new Node(arr.get(i));
            temp = temp.child;
        }
        return head;
    }


    // Helper function to merge two sorted vertical LLs
    public static Node mergeTwoSortedLL(Node t1, Node t2) {

        Node dummyNode = new Node(-1);
        Node temp = dummyNode;

        // Compare and connect the smaller node
        while (t1 != null && t2 != null) {
            if (t1.val <= t2.val) {
                temp.child = t1;
                temp = t1;
                t1 = t1.child;
            } else {
                temp.child = t2;
                temp = t2;
                t2 = t2.child;
            }
            // Remove horizontal connections
            temp.next = null;
        }
        // Connect the remaining nodes
        if (t1 != null) {
            temp.child = t1;
        } else {
            temp.child = t2;
        }
        return dummyNode.child;
    }


    // APPROACH 2: Recursive - In-place Merging Time: O(N * K), Space: O(K) - Recursion stack
    // N = Total nodes, K = Number of vertical lists
    public static Node flattenOptimal(Node head) {

        // Base case: Empty list or last vertical list
        if (head == null || head.next == null) {
            return head;
        }
        // Recursively flatten the remaining linked lists
        Node mergedHead = flattenOptimal(head.next);

        // // Disconnect the horizontal link
        head.next = null;
        // Merge current vertical list with flattened list
        return mergeTwoSortedLL(head, mergedHead);

    }


    // Method to print the flattened vertical linked list
    public static void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.child;
        }
        System.out.println("null");
    }


    public static void main(String[] args) {

        // Create first vertical linked list
        Node head = new Node(5);
        head.child = new Node(7);
        head.child.child = new Node(8);
        head.child.child.child = new Node(30);

        // Create second vertical linked list
        head.next = new Node(10);
        head.next.child = new Node(20);

        // Create third vertical linked list
        head.next.next = new Node(19);
        head.next.next.child = new Node(22);
        head.next.next.child.child = new Node(50);

        // Create fourth vertical linked list
        head.next.next.next = new Node(28);
        head.next.next.next.child = new Node(35);
        head.next.next.next.child.child = new Node(40);
        head.next.next.next.child.child.child = new Node(45);

        // Execute brute force approach
        Node brute = flattenBrute(head);
        System.out.println("Brute Force:");
        printList(brute);

        // Execute recursive approach
        Node optimal = flattenOptimal(head);
        System.out.println("Optimal Approach:");
        printList(optimal);
    }
}
