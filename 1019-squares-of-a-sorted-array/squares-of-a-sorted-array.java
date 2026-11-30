class Solution {
    public int[] sortedSquares(int[] nums) {
        int[] res = new int[nums.length];

        for(int i=0;i<nums.length;i++){
            res[i] = nums[i]*nums[i];
        }

        for(int i=0;i<res.length-1;i++){
            for(int j=i+1;j<res.length;j++){
                if(res[i]>res[j]){
                    int temp = res[i];
                    res[i] = res[j];
                    res[j] = temp;
                }
            }
        }

        return res;
    }
}