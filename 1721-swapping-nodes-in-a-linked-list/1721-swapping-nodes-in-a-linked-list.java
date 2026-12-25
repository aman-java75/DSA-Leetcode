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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode slow = head;
        ListNode fast = head;

        int size = 0;
        while(slow!=null){
            size++;
            slow = slow.next;
        }

        slow = head;

        for(int i=1;i<k;i++){
            slow = slow.next;
        }

        for(int i=1;i<size-k+1;i++){
            fast = fast.next;
        }

        int temp = slow.val;
        slow.val = fast.val;
        fast.val = temp;

        return head;
    }
}