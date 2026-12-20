class Solution {
    public int compress(char[] chars) {
        int readind=0;
        int writeind=0;
        while(readind<chars.length){
            int count=0;
            char curr=chars[readind];
            while(readind<chars.length && curr==chars[readind]){
                count++;
                readind++;
            }
                chars[writeind]=curr;
                 writeind++;
            if(count>1){
                String totcount=String.valueOf(count);
                for(char ch : totcount.toCharArray()){
                    chars[writeind]=ch;
                    writeind++;
                }
            }
        }
        return writeind;

    }
}