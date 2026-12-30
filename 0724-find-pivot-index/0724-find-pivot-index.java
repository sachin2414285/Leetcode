class Solution {
    public int pivotIndex(int[] nums) {
     int n=nums.length;
     int tot=0;
     for(int i=0;i<n;i++){
        tot += nums[i];
     }   
     int lefts=0;
     for(int i=0;i<n;i++){
        int rights= tot - lefts-nums[i];
        if(lefts == rights){
            return i;
        }
        lefts += nums[i];
     }
     return -1;
    }
}