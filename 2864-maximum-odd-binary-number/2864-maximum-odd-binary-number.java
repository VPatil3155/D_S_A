class Solution {
    public String maximumOddBinaryNumber(String s) {
        int onesCount = 0;
        int n = s.length();

        // Count total number of '1's using charAt()
        for (int i = 0; i < n; i++) {
            if (s.charAt(i) == '1') {
                onesCount++;
            }
        }

        StringBuilder result = new StringBuilder();

        // Add (onesCount - 1) '1's at the beginning
        for (int i = 0; i < onesCount - 1; i++) {
            result.append('1');
        }

        // Add all the '0's in the middle
        int zerosCount = n - onesCount;
        for (int i = 0; i < zerosCount; i++) {
            result.append('0');
        }

        // Add the final '1' at the end to ensure it's odd
        result.append('1');

        return result.toString();
    }
}
