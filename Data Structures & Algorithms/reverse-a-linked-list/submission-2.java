/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseList(ListNode head) {
        Stack<ListNode> stack = new Stack<>();
        ListNode newHead = null;
        ListNode current = null;

        if (head == null || head.next == null) return head; 

        while ( head.next != null) {
            stack.push(head);
            head = head.next;
            if (head.next == null) {
                stack.push(head);
            }
        }
        

        while (!stack.isEmpty()) {
            head = stack.pop();
            head.next = null;
            int currentVal = head.val;
            if (newHead == null) {
                newHead = new ListNode(currentVal);
                current = newHead;
            } else {
                current.next = new ListNode(currentVal);
                current = current.next;
            }
        }
        return newHead;
    }
}
