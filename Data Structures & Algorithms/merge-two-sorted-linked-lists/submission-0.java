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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        // 1. Create a dummy node to simplify edge cases
    ListNode dummy = new ListNode(0);
    ListNode curr = dummy;

    // 2. Iterate while both lists have nodes
    while (list1 != null && list2 != null) {
        if (list1.val <= list2.val) {
            curr.next = list1; // Re-link existing node
            list1 = list1.next;
        } else {
            curr.next = list2; // Re-link existing node
            list2 = list2.next;
        }
        curr = curr.next;
    }

    // 3. If one list is exhausted, attach the remainder of the other
    if (list1 != null) {
        curr.next = list1;
    } else {
        curr.next = list2;
    }

    // The result starts at dummy.next
    return dummy.next;
    }
}