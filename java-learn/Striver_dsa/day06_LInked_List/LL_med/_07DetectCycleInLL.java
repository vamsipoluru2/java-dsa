import java.util.HashMap;

public class _07DetectCycleInLL {

    // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

    // APPROACH 1: Brute Force - Using HashMap // Time: O(N), Space: O(N)
    public static boolean detectCycleBrute(ListNode head) {
        HashMap<ListNode, Integer> map = new HashMap<>();
        ListNode temp = head;
        while (temp != null) {
            // If the node is already visited, a cycle exists
            if (map.containsKey(temp)) {
                return true;
            }
            // Store the current node reference
            map.put(temp, 1);
            temp = temp.next;
        }
        // Reached null, so no cycle exists
        return false;
    }


    // APPROACH 2: Optimal - Slow and Fast Pointers// Time: O(N), Space: O(1)
    public static boolean detectCycleOptimal(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;
    // Ensure fast can safely move two steps
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            // If both pointers meet, a cycle exists
            if (slow == fast) {return true;}
        }
        // Fast reached the end, so no cycle exists
        return false;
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
        System.out.println("Brute Force: " +detectCycleBrute(head));

        // Execute optimal approach
        System.out.println("Optimal Approach: " +detectCycleOptimal(head));
    }
}