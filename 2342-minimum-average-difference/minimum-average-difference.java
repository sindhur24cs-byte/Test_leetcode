
class Solution {
    public int minimumAverageDifference(int[] nums) {

        long total = 0;

        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }

        long prefix = 0;
        long min = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < nums.length; i++) {

            prefix += nums[i];

            long leftAvg = prefix / (i + 1);

            long rightAvg = 0;

            if (i != nums.length - 1) {
                rightAvg = (total - prefix) / (nums.length - i - 1);
            }

            long diff = Math.abs(leftAvg - rightAvg);

            if (diff < min) {
                min = diff;
                ans = i;
            }
        }

        return ans;
    }
}
