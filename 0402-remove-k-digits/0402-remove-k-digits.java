class Solution {
    public String removeKdigits(String num, int k) {
        Deque<Character> st=new ArrayDeque<>();
        for( char ch : num.toCharArray()){
            while(k>0 && !st.isEmpty() && st.peek()>ch){
                st.pop();
                k--;
            }
            st.push(ch);            
        }
        // iff all k value are not remove in the string thenn
        while(k>0 && !st.isEmpty()){
            st.pop();
            k--;
        } 
    // reverse the zeros which leading
     StringBuilder str= new StringBuilder();
     while(!st.isEmpty())
     {
        str.append(st.peek());
        st.pop();
     }
     str.reverse();
     // remove leading zeros
     int ind=0;
     while(str.length()>ind && str.charAt(ind)=='0'){
        ind++;
     }
     String ans= str.substring(ind);

     // check result
     if(ans.length()==0){
        return "0";
     }
     else{
        return ans;
     }
    }
}