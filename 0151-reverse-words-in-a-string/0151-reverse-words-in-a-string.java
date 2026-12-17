class Solution {
    public String reverseWords(String s) {
        //  String st= s.trim();
        //   String[] str=st.split("\\s++");
        //   String ans="";
        //   for(int i=str.length-1;i>=0;i--){
        //     ans=ans+str[i];
        //   if(i != 0){
        //     ans =ans+" ";}
        //   }
        //  return ans;



        // int i=s.length()-1;
        // StringBuilder str=new StringBuilder();
        // while(i>=0){
        //     while(i>=0 && s.charAt(i)==' '){
        //         i--;
        //     }
        //     if(i<0){
        //         break;
        //     }
        //     int j=i;
        //     while(j>=0 && s.charAt(j)!=' '){
        //         j--;
        //     }
        //       if(str.length()>0){
        //         str.append(' ');
        //       }
        //     str.append(s.substring(j+1,i+1));
            // int k=i;
            // while(k>=0 && s.charAt(k) ==' '){
            //     k--;
            // }
            // if(str.length()>0){
            //     str.append(' ');

        //     i=j;
        // }
        // return str.toString();



        /// take an other approch

      int i= s.length()-1;
      StringBuilder str=new StringBuilder();
      while(i>=0){
        while(i>=0 && s.charAt(i)==' '){
            i--;
        }
        if(i<0){
            break;
        }
        int j=i;
        while(j>=0 && s.charAt(j)!=' '){
            j--;
        }
        str.append(s.substring(j+1,i+1));
        while(j>=0 && s.charAt(j)==' '){
            j--;
        }
        if(j>=0){
            str.append(' ');
        }
        i=j;
      }
      return str.toString();
    }
}