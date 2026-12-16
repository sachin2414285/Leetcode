class Solution {
    public int longestSubstring(String s, int k) {
        int n=s.length();
        int maxlen=0;
        if(k>n){
            return 0;
        }
        for(int i=0;i<n;i++){
             HashMap< Character,Integer> map=new HashMap<>();
            for(int j=i;j<n;j++){
                char ch=s.charAt(j);
                map.put(ch,map.getOrDefault(ch,0)+1);
                boolean valid= true;
                for(int count: map.values()){
                    if(count<k){
                        valid=false;
                    break;
                    }
                }
                if(valid){
                 maxlen=Math.max(maxlen,j-i+1);
                }
            }
        }
        return maxlen;
    }
}