class Solution {
    public int countPartitions(int[] nums) {
        
        int partition1 = 0;
        int count = 0;

        for(int i = 0; i < nums.length-1; i++){
            int difference = 0;
             int partition2 = 0;
            partition1 += nums[i] ;

             for(int j = i+1; j < nums.length; j++){
                 partition2 += nums[j] ;
             }

            difference = partition1 - partition2 ;
            if(difference % 2 == 0){
                count++;
            }
        }
       
        return count;
    }
}