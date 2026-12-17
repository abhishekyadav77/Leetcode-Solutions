class Solution {
    public int longestArithmetic(int[] nums) {
         int n = nums.length;
        if (n <= 3) return n;

        int[] left = new int[n];
        int[] right = new int[n];
        Arrays.fill(left, 2);
        Arrays.fill(right, 2);
        left[0] = 1;
        right[n - 1] = 1;

        // Longest arithmetic subarray ending at i
        for (int i = 2; i < n; i++) {
            if (nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at i
        for (int i = n - 3; i >= 0; i--) {
            if (nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        int ans = 3;
        for (int i = 0; i < n; i++) {
            // Unchanged subarrays
            ans = Math.max(ans, Math.max(left[i], right[i]));

            // Extend left run by replacing nums[i]
            if (i > 0) {
                ans = Math.max(ans, left[i - 1] + 1);
            }

            // Extend right run by replacing nums[i]
            if (i < n - 1) {
                ans = Math.max(ans, right[i + 1] + 1);
            }

            // Bridge left and right runs by replacing nums[i]
            if (i > 0 && i < n - 1) {
                int gap = nums[i + 1] - nums[i - 1];
                if (gap % 2 == 0) {
                    int diff = gap / 2;
                    int currLen = 3;

                    if (i > 1 && nums[i - 1] - nums[i - 2] == diff) {
                        currLen += left[i - 1] - 1;
                    }
                    if (i < n - 2 && nums[i + 2] - nums[i + 1] == diff) {
                        currLen += right[i + 1] - 1;
                    }
                    ans = Math.max(ans, currLen);
                }
            }
        }

        return ans;
    }
}