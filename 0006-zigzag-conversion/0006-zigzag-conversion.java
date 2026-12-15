class Solution {
    public String convert(String s, int numRows) {
        int n= s.length();
        if(numRows>=n || numRows==1){
            return s;
        }
        StringBuilder str= new StringBuilder();
        int pos=(numRows-1)*2;
        for(int i=0;i<numRows;i++){
            for(int j=i;j<n;j=j+pos){
                 str.append(s.charAt(j));
                 int digonal= j+(numRows-1)*2 -2*i;

                if(i!=0 && i!=numRows-1 && n>digonal){
                    str.append(s.charAt(digonal));
                }
            }
        }
        return str.toString();
    }
}