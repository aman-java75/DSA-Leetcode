class Solution {
    public int threeSumClosest(int[] nums, int target) {
        int n = nums.length;
        int maxDiff = Integer.MAX_VALUE;
        int result = 0;

        Arrays.sort(nums);

        for(int i=0;i<n-2;i++){
            int left = i+1, right = n-1;

            while(left<right){
                int sum = nums[i]+ nums[left] + nums[right];

                if(sum == target){
                    int diff = Math.abs(sum - target);
                    if(diff < maxDiff){
                        maxDiff = diff;
                        result = sum;
                    }
                    left++;
                    right--;
                }
                else if(sum < target){
                    int diff = Math.abs(sum - target);
                    if(diff < maxDiff){
                        maxDiff = diff;
                        result = sum;
                    }
                    left++;
                }else{
                    int diff = Math.abs(sum - target);
                    if(diff < maxDiff){
                        maxDiff = diff;
                        result = sum;
                    }
                    right--;
                }
            }
        }

        return result;
    }
}