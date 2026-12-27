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
        ListNode dummy = new ListNode();
        ListNode temp = dummy;

        ListNode curr = head;

        /*
        while(curr!=null){
            ListNode start = curr;

            // jab tak curr and uska agla same hai curr ko badhao 
            while(curr.next!= null && curr.next.val == curr.val){
                curr = curr.next;
            }

            // agar start and curr same node pe hai matblab curr badha nhi /hai and duplicates nhi h
            if(start == curr){
                temp.next = curr;
                temp = curr;
            }

            // agle set of numbers me badhna hai jab koi duplicates nhi bhi ho
            curr = curr.next;
        }
        */
        
        while(curr!=null){
            boolean dupli = false;

            // jab tak curr and uska agla same hai curr ko badhao and duplicate true 
            while(curr.next!= null && curr.next.val == curr.val){
                dupli = true;
                curr = curr.next;
            }

            // agar dupli false hai to temp ke sath jod do
            if(dupli == false){
                temp.next = curr;
                temp = curr;
            }

            // agle set of numbers me badhna hai jab koi duplicates nhi bhi ho
            curr = curr.next;
        }

        temp.next = null;

        return dummy.next;
    }
}