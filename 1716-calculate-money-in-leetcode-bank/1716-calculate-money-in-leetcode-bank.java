class Solution {
    public int totalMoney(int n) {
        int total = 0;
        int mondayAmount = 1;
        int currentAmount = 1;

        for (int day = 1; day <= n; day++) {
            total += currentAmount;

            if (day % 7 == 0) {
                mondayAmount++;
                currentAmount = mondayAmount;
            } else {
                currentAmount++;
            }
        }

        return total;
    }
}
