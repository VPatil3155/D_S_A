class Solution {
    public int differenceOfSum(int[] nums) {
        int Element_sum = 0;
        int Digit_sum = 0;
        for (int i = 0; i < nums.length; i++){
            int n = nums[i];
            while(n!=0){
            int digit = n % 10;
            Digit_sum += digit;
            n = n / 10;
            } 
        }
        for(int n:nums){
            Element_sum += n;
        }
       return Math.abs( Element_sum - Digit_sum);
    }
}