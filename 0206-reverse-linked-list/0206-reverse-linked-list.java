class Solution {
    public ListNode reverseList(ListNode head) {

        // Initially prev is null
        ListNode prev = null;

        // curr starts from head
        ListNode curr = head;

        while (curr != null) {

            // Store the next node
            ListNode next = curr.next;

            // Reverse the link
            curr.next = prev;

            // Move prev one step forward
            prev = curr;

            // Move curr one step forward
            curr = next;
        }

        // prev becomes the new head
        return prev;
    }
}