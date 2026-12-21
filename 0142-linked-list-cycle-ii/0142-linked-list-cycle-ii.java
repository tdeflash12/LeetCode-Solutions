
public class Solution {
    public ListNode detectCycle(ListNode head) {

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect whether cycle exists
        while (fast != null && fast.next != null) {

            slow = slow.next;       // Move 1 step
            fast = fast.next.next;  // Move 2 steps

            // Step 2: Both pointers meet
            if (slow == fast) {

                // Step 3: Move slow back to head
                slow = head;

                // Step 4: Move both one step
                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                // Step 5: Cycle starting node
                return slow;
            }
        }

        // No cycle found
        return null;
    }
}
