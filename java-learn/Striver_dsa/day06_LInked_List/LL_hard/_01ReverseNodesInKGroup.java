// ques:Given the head of a singly linked list containing integers,
//  reverse the nodes of the list in groups of k and return the head of the modified list.
//  If the number of nodes is not a multiple of k, then the remaining nodes at the end should be kept as is and not reversed.

public class _01ReverseNodesInKGroup {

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
    public static ListNode getKthNode(ListNode temp, int k) {
        k--;

        while (temp != null && k > 0) {
            temp = temp.next;
            k--;
        }
        return temp;
    }

    // Helper function to reverse a linked list
    public static ListNode reverseLL(ListNode head) {
        ListNode temp = head;
        ListNode prev = null;

        while (temp != null) {
            ListNode run = temp.next;
            temp.next = prev;
            prev = temp;
            temp = run;
        }
        return prev;
    }

    // OPTIMAL APPROACH - Reversing K Groups  Time: O(N), Space: O(1)
    public static ListNode reverseKGroup(ListNode head, int k) {

        ListNode temp = head;
        ListNode prevLast = null;

        while (temp != null) {

            // Step 1: Find the Kth node
            ListNode kthNode = getKthNode(temp, k);

            // If fewer than K nodes remain, leave them unchanged
            if (kthNode == null) {
                if (prevLast != null) {
                    prevLast.next = temp;
                }
                break;
            }

            // Step 2: Store the next group's starting node
            ListNode nextNode = kthNode.next;
            // Step 3: Disconnect the current K group
            kthNode.next = null;
            // Step 4: Reverse the current K group
            reverseLL(temp);
            // Step 5: Connect the reversed group
            if (temp == head) {
                head = kthNode;
            } else {
                prevLast.next = kthNode;
            }
            // Step 6: Update the previous group's last node
            prevLast = temp;
            // Step 7: Move to the next group
            temp = nextNode;
        }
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

        // Reverse nodes in K groups
        head = reverseKGroup(head, k);

        System.out.println("After Reversing K Groups:");
        printList(head);
    }
} 