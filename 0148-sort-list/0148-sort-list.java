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
    public ListNode sortList(ListNode head) {

        if(head==null || head.next == null) return head;

        ListNode slow = head;
        ListNode fast = head;

        while(fast.next!=null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }

        ListNode head2 = slow.next;
        slow.next = null;

        ListNode l1 = sortList(head);
        ListNode l2 = sortList(head2);
        return mergeList(l1, l2);
    }

    static ListNode mergeList(ListNode h1, ListNode h2){
        ListNode t1 = h1;
        ListNode t2 = h2;

        ListNode dummy = new ListNode();
        ListNode temp = dummy;

        while(t1!=null & t2!=null){
            if(t1.val <= t2.val){
                temp.next = t1;
                t1 = t1.next;
            }else{
                temp.next = t2;
                t2 = t2.next;
            }
            temp = temp.next;
        }

        if(t1!=null){
            temp.next = t1;
        }

        if(t2!=null){
            temp.next = t2;
        }

        return dummy.next;
    }
}