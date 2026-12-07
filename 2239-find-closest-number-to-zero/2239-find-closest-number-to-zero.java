class Solution {
    public int findClosestNumber(int[] nums) {
        // int n=nums.length;
        // int min=Integer.MAX_VALUE;
        // for(int i=0;i<n;i++){
        //    int val=Math.abs(nums[i]);
        //    if(val<min){
        //     min=val;
        //    }
        //    else if(val==min){
        //         min=Math.max(min,nums[i]);
        //    }
        // }
        // return min;

        int ans = nums[0];
        for(int i=1; i<nums.length; i++) {
            if(Math.abs(nums[i]) < Math.abs(ans) ||
              (Math.abs(nums[i]) == Math.abs(ans) && nums[i] > ans)) {
                ans = nums[i];
            }
        }
        return ans;
    }
}