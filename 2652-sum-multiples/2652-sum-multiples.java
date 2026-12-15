class Solution {
    public int sumOfMultiples(int n) {
        int add =0;
        for (int i = 1 ; i <= n ; i++ ){
            if(i%3==0){
                add+=i;
            }
            else if(i%5==0){
                add+=i;
            }
            else if(i%7==0){
                add+=i;
            }
        }
        return add ;
    }
}