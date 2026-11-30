import java.util.HashMap;

public class _08StartingNodeOfLoop {

    // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // APPROACH 1: Brute Force - Using HashMap
    // Time: O(N), Space: O(N)
    public static ListNode startingNodeBrute(ListNode head) {
        HashMap<ListNode, Integer> map = new HashMap<>();
        ListNode temp = head;

        while (temp != null) {
            // If the node is already visited, it is the starting node
            if (map.containsKey(temp)) {
                return temp;
            }
            // Store the current node reference
            map.put(temp, 1);
            temp = temp.next;
        }
        // No cycle exists
        return null;
    }


    // APPROACH 2: Optimal - Slow and Fast Pointers
    // Time: O(N), Space: O(1)
    public static ListNode startingNodeOptimal(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect whether a cycle exists
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // If both pointers meet, a cycle exists
            if (slow == fast) {

                // Step 2: Reset slow pointer to head
                slow = head;

                // Step 3: Move both pointers one step at a time
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                // Step 4: Meeting point is the starting node
                return slow;
            }
        }
        // No cycle exists
        return null;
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

        // Store the starting node of the cycle (node 3)
        ListNode cycleStart = head.next.next;

        // Find the last node
        ListNode temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }

        // Create a cycle by connecting node 9 to node 3
        temp.next = cycleStart;

        // Execute brute force approach
        ListNode brute = startingNodeBrute(head);
        System.out.println("Brute Force: " +
                (brute != null ? brute.val : "null"));

        // Execute optimal approach
        ListNode optimal = startingNodeOptimal(head);
        System.out.println("Optimal Approach: " +
                (optimal != null ? optimal.val : "null"));
    }
}