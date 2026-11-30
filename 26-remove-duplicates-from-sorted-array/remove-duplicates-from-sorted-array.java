class Solution {
    public int removeDuplicates(int[] nums) {
        int i = 0, j = 1;
        int count=1;

        while(j<nums.length){
            if(nums[j] != nums[j-1]){
                nums[i+1] = nums[j];
                count++;
                i++;
            }
            j++;
        }
        return count;
    }
}