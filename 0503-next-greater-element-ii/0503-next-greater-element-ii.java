class Solution {
    public int[] nextGreaterElements(int[] nums){
        int n=nums.length;
        int[] ans = new int[n];
        Deque<Integer> st=new ArrayDeque<>();
        for(int i=0;i<n;i++){
            ans[i]=-1;
        }
        for(int i=2*(n-1);i>=0;i--){
            int ind=i%n;
            int val=nums[ind];
            while(!st.isEmpty()&&st.peek()<=val){
                st.pop();
            }
            if(n>i && !st.isEmpty()){
               // ans.set(i, st.peek());
                ans[i]=st.peek();
            }
            st.push(val);
        }
        return ans;
    }
}