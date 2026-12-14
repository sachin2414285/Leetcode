class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
        List<List<Integer>> ans=new ArrayList<>();
        ans.add(new ArrayList<>());
        int start=0;
        int last=0;
        Arrays.sort(nums);
        for(int i=0;i<nums.length;i++){
            int n=ans.size();
            if(i>0 && nums[i]==nums[i-1]){
                 start=last+1;
            }
            else{
                start=0;
            }
            for(int j=start;j<n;j++){
                List<Integer>temp=new ArrayList<>(ans.get(j));
                temp.add(nums[i]);
                ans.add(temp);
            }
            last=n-1;
        }
       return ans;
    }
}