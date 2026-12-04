class Solution {
    public int findSubstringInWraproundString(String s) {

        int[] dp = new int[26];
        int k = 0;

        for (int i = 0; i < s.length(); i++) {

            if (i > 0 && (s.charAt(i) - s.charAt(i - 1) + 26) % 26 == 1) {
                k++;
            }
            else {
                k = 1;
            }

            int index = s.charAt(i) - 'a';

            dp[index] = Math.max(dp[index], k);
        }

        int sum = 0;

        for (int i = 0; i < 26; i++) {
            sum += dp[i];
        }

        return sum;
    }
}