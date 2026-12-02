public class _02RotateLL {
    // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    
     // Helper function to find the Kth node
    public static ListNode findKthNode(ListNode temp, int k) {
        k--;

        while (temp != null && k > 0) {
            temp = temp.next;
            k--;
        }
        return temp;
    }


    // OPTIMAL APPROACH - Rotating Linked List// Time: O(N), Space: O(1)
    public static ListNode rotateRight(ListNode head, int k) {
        // Edge cases
        if (head == null || head.next == null || k == 0) {
            return head;
        }
        ListNode tail = head;
        int length = 1;
        // Step 1: Find the length and reach the tail node
        while (tail.next != null) {
            length++;
            tail = tail.next;
        }
        // Step 2: Handle K greater than the length
        k = k % length;
        // If K is a multiple of length, no rotation is required
        if (k == 0) {
            return head;
        }
        // Step 3: Connect tail to head to form a circular LL
        tail.next = head;
        ListNode newLastNode = findKthNode(head, length - k);

        // Update the head
        head = newLastNode.next;

        // Break the circular connection
        newLastNode.next = null;

        return head;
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

        // Create a linked list from 1 to 9
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        head.next.next.next = new ListNode(4);
        head.next.next.next.next = new ListNode(5);
        head.next.next.next.next.next = new ListNode(6);
        head.next.next.next.next.next.next = new ListNode(7);
        head.next.next.next.next.next.next.next = new ListNode(8);
        head.next.next.next.next.next.next.next.next = new ListNode(9);

        int k = 3;

        System.out.println("Original Linked List:");
        printList(head);

        // Rotate the linked list by K positions
        head = rotateRight(head, k);

        System.out.println("Rotated Linked List:");
        printList(head);
    }
}
