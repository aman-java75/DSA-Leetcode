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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next==null) return head;

        ListNode s = head;
        ListNode t = head.next;

        while(t!=null){
            if(s.val == t.val) s.next = t.next;
            else s = t;
            t = t.next;
        }
        return head;
    }
}