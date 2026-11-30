import java.util.HashMap;

public class _06IntersectionOfYLL {
    // Linked List Node structure
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
            this.next = null;
        }
    }

        // APPROACH 1: Brute Force - Using HashMap  Time: O(N + M), Space: O(N)
        public ListNode intersectionBrute(ListNode headA,ListNode headB) {

            HashMap<ListNode, Integer> map = new HashMap<>();
            ListNode temp = headA;

            while (temp != null) {
                map.put(temp, 1);
                temp = temp.next;
            }
            temp = headB;
            // Check whether any node of list B exists in map
            while (temp != null) {
                if (map.containsKey(temp)) {
                    return temp;
                }
                temp = temp.next;
            }
            // No intersection found
            return null;
        }


    // APPROACH 2: Better - Using Length Difference// Time: O(N + M), Space: O(1)
    public ListNode intersectionBetter(ListNode headA, ListNode headB) {

        ListNode t1 = headA;
        ListNode t2 = headB;

        int n1 = 0;
        int n2 = 0;

        // Calculate length of list A & B
        while (t1 != null) {
            n1++;
            t1 = t1.next;
        }
        while (t2 != null) {
            n2++;
            t2 = t2.next;
        }
        // Reset pointers to their respective heads
        t1 = headA;
        t2 = headB;
        // Pass the shorter list first and longer list second
        if (n1 < n2) {
            return collisionPoint(t1, t2, n2 - n1);
        } else {
            return collisionPoint(t2, t1, n1 - n2);
        }
    }

    public ListNode collisionPoint(ListNode t1, ListNode t2, int d) {
        // Move the longer list pointer by d nodes
        while (d > 0) {
            d--;
            t2 = t2.next;
        }

        // Move both pointers simultaneously until they meet
        while (t1 != t2) {
            t1 = t1.next;
            t2 = t2.next;
        }
        return t1;
    }

            // APPROACH 3: Optimal - Two Pointer Switching// Time: O(N + M), Space: O(1)
            public ListNode intersectionOptimal(ListNode headA,ListNode headB) {
                ListNode t1 = headA;
                ListNode t2 = headB;
                // Move both pointers until they meet
                while (t1 != t2) {                   
                    t1 = t1.next;
                    t2 = t2.next;
                    // Switch t1 to headB when it reaches null
                    if (t1 == t2) {return t1;}
                    // Switch t2 to headA when it reaches null
                    if (t1 == null) {t1 = headB;}
                    if (t2 == null) {t2 = headA;}
            }
            // Intersection node or null
            return t1;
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


        // Main method
        public static void main(String[] args) {

            _06IntersectionOfYLL obj = new _06IntersectionOfYLL();

            // Create the common intersecting portion
            ListNode common = new ListNode(7);
            common.next = new ListNode(8);
            common.next.next = new ListNode(9);

            // Create Linked List A
            ListNode headA = new ListNode(1);
            headA.next = new ListNode(2);
            headA.next.next = common;

            // Create Linked List B
            ListNode headB = new ListNode(4);
            headB.next = new ListNode(5);
            headB.next.next = new ListNode(6);
            headB.next.next.next = common;

            // Print both linked lists
            System.out.println("Linked List A:");
            printList(headA);

            System.out.println("Linked List B:");
            printList(headB);

            // Execute brute force approach
            ListNode brute = obj.intersectionBrute(headA, headB);

            System.out.println("Brute Force: " +
                    (brute != null ? brute.val : "null"));

            // Execute better approach
            ListNode better = obj.intersectionBetter(headA, headB);

            System.out.println("Better Approach: " +
                    (better != null ? better.val : "null"));

            // Execute optimal approach
            ListNode optimal = obj.intersectionOptimal(headA, headB);

            System.out.println("Optimal Approach: " +
                    (optimal != null ? optimal.val : "null"));
        }
    }