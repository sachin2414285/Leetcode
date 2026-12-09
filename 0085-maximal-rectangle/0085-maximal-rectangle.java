class Solution {
    public int[] previousSmaller(int[] heights) {
        int n=heights.length;
        int[] prev= new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=0;i<n;i++){
            while(!st.isEmpty()&&heights[st.peek()]>=heights[i]) {
                st.pop();
            }
            if(!st.isEmpty()) {
                prev[i] = st.peek();
        }
            else {
                prev[i]=-1;
            }
            st.push(i);
        }
        return prev;
    }
    public int[] nextSmaller(int[] heights) {
        int n = heights.length;
        int[] next=new int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i = n-1; i >= 0; i--) {
            while(!st.isEmpty() && heights[st.peek()] >= heights[i]) {
                st.pop();
            }
            if(!st.isEmpty()) {
                next[i]=st.peek();
            }
            else{
                next[i]=n;
            }
            st.push(i);
        }
        return next;
    }
    public int largestRectangleArea(int[] heights) {
        int n=heights.length;
        int[] prev=previousSmaller(heights);
        int[] next=nextSmaller(heights);
        int max=0;
        for(int i=0;i<n;i++) {
            int height=heights[i];
            int width=next[i]-prev[i]-1;
            int area=height*width;
            max=Math.max(max,area);
        }
            return max;
        }
    public int maximalRectangle(char[][] matrix) {
        int n=matrix.length;
        int m=matrix[0].length;
        int[] res =new int[m];   
        int maxsize=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(matrix[i][j]=='1'){
                     res[j]++;
                }
                else{
                    res[j]=0;
                }
            }
            int max=largestRectangleArea(res);
               maxsize=Math.max(max,maxsize); 
        }
        return maxsize;

    }
}