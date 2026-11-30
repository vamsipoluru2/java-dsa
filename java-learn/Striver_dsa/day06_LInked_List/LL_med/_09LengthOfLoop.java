import java.util.HashMap;

public class _09LengthOfLoop {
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
    public static int lengthOfLoopBrute(ListNode head) {
        HashMap<ListNode, Integer> map = new HashMap<>();
        ListNode temp = head;
        int timer = 1;

        while (temp != null) {

            // If the node is already visited, calculate loop length
            if (map.containsKey(temp)) {
                int value = map.get(temp);
                return timer - value;
            }

            // Store the node reference along with its visiting time
            map.put(temp, timer);
            timer++;
            temp = temp.next;
        }

        // No cycle exists
        return 0;
    }


    // APPROACH 2: Optimal - Slow and Fast Pointers
    // Time: O(N), Space: O(1)
    public static int lengthOfLoopOptimal(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Detect whether a cycle exists
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            // If both pointers meet, calculate the loop length
            if (slow == fast) {
                return findLength(slow, fast);
            }
        }

        // No cycle exists
        return 0;
    }

    // Helper function to calculate the length of the loop
    public static int findLength(ListNode slow, ListNode fast) {
        int count = 1;
        fast = fast.next;

        // Keep slow stationary and move fast around the loop
        while (slow != fast) {
            count++;
            fast = fast.next;
        }

        return count;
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
        System.out.println("Brute Force: " + lengthOfLoopBrute(head));

        // Execute optimal approach
        System.out.println("Optimal Approach: " + lengthOfLoopOptimal(head));
    }
}
