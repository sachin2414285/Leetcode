class Solution {
    public int maximumLength(String s) {
        int n=s.length();
        int maxlen=-1;
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=i;j<n;j++){
                String sub=s.substring(i,j+1);
                 boolean valid=true;
                for(int k=1;k<sub.length();k++){
                    if(sub.charAt(k)!=sub.charAt(0)){
                            valid=false;
                            break;
                    }
                }
                    if(valid){
                    map.put(sub,map.getOrDefault(sub,0)+1);
                    if(map.get(sub)>=3){
                        maxlen=Math.max(maxlen,sub.length());
                    }
                    }
                }
            }
        return maxlen;
    }
}