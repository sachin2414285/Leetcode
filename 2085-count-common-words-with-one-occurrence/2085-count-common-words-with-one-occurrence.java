class Solution {
    public int countWords(String[] words1, String[] words2) {
        // int n=words1.length;
        // int m=words2.length;
        // int count=0;
        // for(int i=0;i<n;i++){
        //   int freq1=0;
        //   int freq2=0;
        //     for(int j=0;j<n;j++){
        //         if(words1[i].equals(words1[j])){
        //             freq1++;
        //         }
        //     }
        //       for(int j=0;j<m;j++){
        //         if(words1[i].equals(words2[j])){
        //             freq2++;
        //         }
        //       }
        //       if(freq1==1 && freq2==1){
        //         count++;
        //       }
        // }
        // return count;


        //using hashmap...

       int n=words1.length;
       int m=words2.length;
       int count=0;
       HashMap<String ,Integer> map1=new HashMap<>();
       HashMap<String ,Integer> map2=new HashMap<>();
       for(int i=0;i<n;i++){
        map1.put(words1[i],map1.getOrDefault(words1[i],0)+1);
       }
        for(int i=0;i<m;i++){
        map2.put(words2[i],map2.getOrDefault(words2[i],0)+1);
       }
       for(int i=0;i<n;i++){
        String s=words1[i];
        if(map1.get(s)==1 && map2.getOrDefault(s,0)==1){
            count++;
        }
       }
       return count;
    }
}