class Solution {
    public int largestRectangleArea(int[] heights) {
       int n=heights.length;
       int [] prev=new int[n];
       int [] next=new int[n];
       Deque<Integer>st=new ArrayDeque<>();
     for(int i=0;i<n;i++){
        prev[i]=-1;
             }
    for(int i=0;i<n;i++){
        int val=heights[i];
        while(!st.isEmpty() &&  heights[st.peek()]>=val){
            st.pop();
        }
        if(!st.isEmpty()){
            prev[i]=st.peek();
        }
        st.push(i);
    }

   Deque<Integer>stt=new ArrayDeque<>();
     for(int i=0;i<n;i++){
        next[i]=n;
             }
    for(int i=n-1;i>=0;i--){
        int val=heights[i];
        while(!stt.isEmpty() && heights[stt.peek()]>=val){
            stt.pop();
        }
        if(!stt.isEmpty()){
            next[i]=stt.peek();
        }
        stt.push(i);
    }
     
     //find histrogram
     int max=-1;
     for(int i=0;i<n;i++){
       int  heigth=heights[i];
       int width=next[i]-prev[i]-1;
       int area=heigth*width;
       max=Math.max(max,area);
     }
 return max;

    }
}