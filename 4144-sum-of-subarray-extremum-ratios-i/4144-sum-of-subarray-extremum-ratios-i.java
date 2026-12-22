class Solution {
    public double extremumRatioSum(int[] nums) {
        int n=nums.length;
        double ans=0;
        for(int i=0;i<n;i++){
            int max=nums[i];
            int min=nums[i];
            for(int j=i;j<n;j++){
                max=Math.max(nums[j],max);
                min=Math.min(nums[j],min);
            ans+=(double)max/min;
            }
        }        
        return ans;
    }
}