class Solution {
    public long subArrayRanges(int[] nums) {
         int n = nums.length;
        long answer = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        // 1. Subtract sum of all subarray minimums
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] >= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer -= (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }

        stack.clear();

        // 2. Add sum of all subarray maximums
        for (int right = 0; right <= n; right++) {
            while (!stack.isEmpty() && (right == n || nums[stack.peek()] <= nums[right])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer += (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.push(right);
        }

        return answer;
    }
}