class Solution {
    public String removeDuplicates(String s) {
        // int n=s.length();
        // Deque<Character> st=new ArrayDeque<>();
        // for(char ch: s.toCharArray()){
        //     if(!st.isEmpty()){
        //         if(st.peek()==ch){
        //             st.pop();
        //         }
        //         else{
        //             st.push(ch);
        //         }
        //     }
        //     else{
        //         st.push(ch);
        //     }
        // }
        // StringBuilder str= new StringBuilder();
        // while(!st.isEmpty()){
        // str.append(st.peek());
        // st.pop();
        // }
        // return str.reverse().toString();
        StringBuilder str= new StringBuilder();
        int n=s.length();
        for(int i=0;i<n;i++){
            char ch=s.charAt(i);
            if(str.length()>0 && str.charAt(str.length()-1)==ch){
                str.deleteCharAt(str.length()-1);
            }
            else{
                str.append(ch);
            }
        }
        return str.toString();
    }
}