import java.util.ArrayList;
import java.util.Collections;

public class _04SortOfLL {
 // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // APPROACH 1: Brute Force - Using ArrayList Time: O(N log N), Space: O(N)
    public static ListNode sortBrute(ListNode head) {
        ArrayList<Integer> arr = new ArrayList<>();
        ListNode temp = head;

        // Store all node values in the array
        while (temp != null) {
            arr.add(temp.val);
            temp = temp.next;
        }
        Collections.sort(arr);
        temp = head;
        int i = 0;
        // Replace existing node values with sorted values
        while (temp != null) {
            temp.val = arr.get(i);
            i++;
            temp = temp.next;
        }
        return head;
    }

    public static ListNode findMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;//to find first middle in case of even length

        // Find the first middle in case of even length
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Helper function to merge two sorted linked lists
    public static ListNode mergeTwoSortedLL(ListNode head1, ListNode head2) {
        ListNode t1 = head1;
        ListNode t2 = head2;

        ListNode dummyNode = new ListNode(-1);
        ListNode temp = dummyNode;

        // Compare and connect the smaller node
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
        return dummyNode.next;
    }


    // APPROACH 2: Optimal - Merge Sort Time: O(N log N), Space: O(log N) - Recursion stack
    public static ListNode sortOptimal(ListNode head) {

        // Base case: Empty list or single node
        if (head == null || head.next == null) {
            return head;
        }
        ListNode middle = findMiddle(head);
        // Divide the linked list into two halves
        ListNode leftHead = head;
        ListNode rightHead = middle.next;

        // Disconnect both halves
        middle.next = null;
        // Recursively sort both halves
        leftHead = sortOptimal(leftHead);
        rightHead = sortOptimal(rightHead);

        // Merge both sorted linked lists
        return mergeTwoSortedLL(leftHead, rightHead);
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

        // Create linked list for brute force
        ListNode head1 = new ListNode(4);
        head1.next = new ListNode(2);
        head1.next.next = new ListNode(1);
        head1.next.next.next = new ListNode(6);
        head1.next.next.next.next = new ListNode(3);
        head1.next.next.next.next.next = new ListNode(5);

        // Create linked list for optimal approach
        ListNode head2 = new ListNode(4);
        head2.next = new ListNode(2);
        head2.next.next = new ListNode(1);
        head2.next.next.next = new ListNode(6);
        head2.next.next.next.next = new ListNode(3);
        head2.next.next.next.next.next = new ListNode(5);

        System.out.println("Original Linked List:");
        printList(head1);

        // Execute brute force approach
        head1 = sortBrute(head1);
        System.out.println("Brute Force:");
        printList(head1);

        // Execute optimal approach
        head2 = sortOptimal(head2);
        System.out.println("Optimal Approach:");
        printList(head2);
    }
}
