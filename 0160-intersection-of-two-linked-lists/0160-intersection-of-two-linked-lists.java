
public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        int sizeA = 0, sizeB=0;

        ListNode tempA = headA, tempB = headB;

        while(tempA!=null){
            sizeA++;
            tempA = tempA.next;
        }

        while(tempB!=null){
            sizeB++;
            tempB = tempB.next;
        }

        tempA = headA;
        tempB = headB;

        if(sizeA > sizeB){
            for(int i=1;i<=sizeA-sizeB;i++){
                tempA = tempA.next;
            }
        }else{
            for(int i=1;i<=sizeB-sizeA;i++){
                tempB = tempB.next;
            }
        }

        while(tempA!=tempB){
            tempA = tempA.next;
            tempB = tempB.next;
        }
        return tempA;
    }
}