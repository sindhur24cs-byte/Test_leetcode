class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        
        // left[i] = length of longest arithmetic subarray ending at index i
        int[] left = new int[n];
        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 2;
            }
        }

        // right[i] = length of longest arithmetic subarray starting at index i
        int[] right = new int[n];
        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 2;
            }
        }

        // Extend at the two boundaries
        int ans = Math.max(left[n - 2] + 1, right[1] + 1);

        // Try replacing nums[i] for each interior index i
        for (int i = 1; i < n - 1; i++) {
            // Option 1 & 2: extend left or right by changing nums[i]
            ans = Math.max(ans, Math.max(left[i - 1] + 1, right[i + 1] + 1));

            // Option 3: bridge nums[i - 1] and nums[i + 1] by changing nums[i]
            int diff = nums[i + 1] - nums[i - 1];
            if (diff % 2 == 0) {
                int d = diff / 2;
                
                boolean canLeft = (i == 1) || (nums[i - 1] - nums[i - 2] == d);
                boolean canRight = (i == n - 2) || (nums[i + 2] - nums[i + 1] == d);

                if (canLeft && canRight) {
                    ans = Math.max(ans, left[i - 1] + 1 + right[i + 1]);
                } else if (canLeft) {
                    ans = Math.max(ans, left[i - 1] + 2);
                } else if (canRight) {
                    ans = Math.max(ans, right[i + 1] + 2);
                }
            }
        }

        return ans;
    }
}