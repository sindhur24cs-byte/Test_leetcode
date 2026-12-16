import java.util.Arrays;

class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2) {
            return n;
        }

        int[] left = new int[n];
        Arrays.fill(left, 1);
        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            }
        }

        int[] right = new int[n];
        Arrays.fill(right, 1);
        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 1;
        for (int len : left) {
            ans = Math.max(ans, len);
        }

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
            }
        }

        return ans;
    }
}