class Solution {
    public int lengthOfLongestSubstring(String s) {
        int n= s.length();
        HashSet<Character> set=new HashSet<>();
        int maxleng=0;
        int left=0;
        for(int i=0;i<n;i++){
            while(set.contains(s.charAt(i))){
                set.remove(s.charAt(left));
                left++;
            }
            set.add(s.charAt(i));
            maxleng=Math.max(maxleng,i-left+1);
        }
        return maxleng;
    }
}