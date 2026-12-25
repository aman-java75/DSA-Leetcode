/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        boolean res = false;
        ListNode slow = head;
        ListNode fast = head;

        if(head==null || head.next==null) return res;

        while(fast!=null && fast.next!=null){
            
            slow = slow.next;
            fast = fast.next.next;

            if(slow == fast){
                res = true;
                return res;
            }
        }
        return res;
    }
}