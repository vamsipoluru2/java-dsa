import java.util.ArrayList;
import java.util.Collections;

public class _03MergeTwoSortedLL {
    
    // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // APPROACH 1: Brute Force - Using ArrayList   Time: O((N + M) log(N + M)), Space: O(N + M)
    public static ListNode mergeBrute(ListNode head1, ListNode head2) {

        ArrayList<Integer> arr = new ArrayList<>();
        ListNode t1 = head1;
        ListNode t2 = head2;

        // Store all values of the linked list
        while (t1 != null) {
            arr.add(t1.val);
            t1 = t1.next;
        }
        while (t2 != null) {
            arr.add(t2.val);
            t2 = t2.next;
        }
        Collections.sort(arr); // Sort the array
        return convertArrToLL(arr);
    }

    // Helper function to convert ArrayList into Linked List
    public static ListNode convertArrToLL(ArrayList<Integer> arr) {
        if (arr.isEmpty()) {
            return null;
        }
        ListNode head = new ListNode(arr.get(0));
        ListNode temp = head;
        for (int i = 1; i < arr.size(); i++) { // Create and connect new nodes
            temp.next = new ListNode(arr.get(i));
            temp = temp.next;
        }
        return head;
    }


    // APPROACH 2: Optimal - Two Pointers and Dummy Node  Time: O(N + M), Space: O(1)
    public static ListNode mergeOptimal(ListNode head1, ListNode head2) {
        ListNode t1 = head1;
        ListNode t2 = head2;

        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;

        // Compare nodes and connect the smaller node
        while (t1 != null && t2 != null) {
            if (t1.val <= t2.val) {
                temp.next = t1;
                temp = t1;
                t1 = t1.next;
            } else {
                temp.next = t2;
                temp = t2;
                t2 = t2.next;
            }
        }
        // Connect the remaining nodes
        if (t1 != null) {
            temp.next = t1;
        } else {
            temp.next = t2;
        }
        // Return the merged list excluding the dummy node
        return dummyNode.next;
    }


    // Method to print the linked list
    public static void printList(ListNode head) {
        ListNode temp = head;

        while (temp != null) {
            System.out.print(temp.val + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {

        // Create the first sorted linked list
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(3);
        head1.next.next = new ListNode(5);
        head1.next.next.next = new ListNode(7);

        // Create the second sorted linked list
        ListNode head2 = new ListNode(2);
        head2.next = new ListNode(4);
        head2.next.next = new ListNode(6);
        head2.next.next.next = new ListNode(8);
        head2.next.next.next.next = new ListNode(9);

        System.out.println("Linked List 1:");
        printList(head1);

        System.out.println("Linked List 2:");
        printList(head2);

        // Execute brute force approach
        ListNode brute = mergeBrute(head1, head2);
        System.out.println("Brute Force:");
        printList(brute);

        // Execute optimal approach
        ListNode optimal = mergeOptimal(head1, head2);
        System.out.println("Optimal Approach:");
        printList(optimal);
    }
}
