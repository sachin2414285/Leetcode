class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        //....Brute force....
        // int n=nums.length;
        // int m=operations.length;
        // for(int i=0;i<m;i++){
        //     int val1=operations[i][0];
        //     int val2=operations[i][1];
        // for(int j=0;j<n;j++){
        //     if(nums[j]==val1){
        //         nums[j]=val2;
        //         break;
        //     }
        // }
        // }
        // return nums;
        

        //......... using hash map...

        HashMap<Integer,Integer> map= new HashMap<>();
        int n= nums.length;
        int m=operations.length;
    //     for(int i=0;i<n;i++){
    //         map.put(nums[i],i);
    //     }
    //     for(int i=0;i<m;i++){
    //         int val1=operations[i][0];
    //         int val2=operations[i][1];
    //           int postion= map.get(val1);
    //             nums[postion]=val2;
    //         map.remove(val1);
    //         map.put(val2,i);
    //     }
    //   return nums;


    for(int i=0;i<n;i++){
        map.put(nums[i],i);
    }
    for(int i=0;i<m;i++){
        int val1=operations[i][0];
        int val2=operations[i][1];
        int postion=map.get(val1);
        nums[postion]=val2;
        map.remove(val1);
        map.put(val2,postion);
    }
    return nums;
    }
}