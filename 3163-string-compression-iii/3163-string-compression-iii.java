class Solution {
    public String compressedString(String word) {
        char[] arr = word.toCharArray();
        int m=arr.length;
        StringBuilder com=new StringBuilder();
        int readind=0;
       while(readind<m){
         int count=0;
         char curr=arr[readind];
          while(readind<m && curr==arr[readind] && count<9){
            count++;
            readind++;
          }
           com.append(count);
           com.append(curr);
            
          }
          return com.toString();
    }
}