class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;
        int ans = 1;
        int pre = 0; // Length of the previous non-decreasing segment
        int l = 0;

        while (l < n) {
            int r = l;
            // Find the end of the current non-decreasing segment
            while (r + 1 < n && nums[r] <= nums[r + 1]) {
                r++;
            }
            
            int len = r - l + 1;
            // Extend current segment by 1 if there's an adjacent element to replace
            ans = Math.max(ans, Math.min(n, len + 1));

            // Check if the previous segment and current segment can be merged
            if (l > 0 && (pre == 1 || len == 1 || nums[l - 2] <= nums[l] || nums[l - 1] <= nums[l + 1])) {
                ans = Math.max(ans, pre + len);
            }

            pre = len;
            l = r + 1;
        }

        return ans;
    }
}