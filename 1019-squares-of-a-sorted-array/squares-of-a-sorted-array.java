class Solution {
    public int[] sortedSquares(int[] nums) {
        List<Integer> neg = new ArrayList<>();
        List<Integer> pos = new ArrayList<>();

        for(int num : nums){
            if(num<0){
                neg.add(num);
            }else{
                pos.add(num);
            }
        }

        // case 1 : only positives exist
        if(neg.size()==0){
            for(int i=0;i<pos.size();i++){
                pos.set(i, pos.get(i)*pos.get(i));
            }
            return pos.stream().mapToInt(Integer::intValue).toArray();
        }

        // case 2 : only negatives exist
        if(pos.size()==0){
            for(int i=0;i<neg.size();i++){
                neg.set(i,neg.get(i)*neg.get(i));
            }
            Collections.reverse(neg);
            return neg.stream().mapToInt(Integer::intValue).toArray();
        }

        // case 3  : both positive and negative exist

        int n1 = pos.size(), n2 = neg.size();

        int[] res = new int[n1+n2];

        // square negative and reverse
        for(int i=0;i<n2;i++){
            neg.set(i,neg.get(i)*neg.get(i));
        }
        Collections.reverse(neg);

        // square of psoitives
        for(int i=0;i<n1;i++){
            pos.set(i,pos.get(i)*pos.get(i));
        }

        // now we have 2 sorted arraylist, merge them
        int first = 0, second=0, idx=0; 
        while(first<n1 && second<n2){
            if(pos.get(first)<neg.get(second)){
                res[idx] = pos.get(first);
                idx++;
                first++;
            }else{
                res[idx] = neg.get(second);
                idx++;
                second++;
            }
        }

        while(first<n1){
            res[idx] = pos.get(first);
            first++;
            idx++;
        }

        while(second<n2){
            res[idx] = neg.get(second);
            second++;
            idx++;
        }

        return res;
    }
}