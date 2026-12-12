class Solution {
    public long maxProduct(int[] nums) {
        long largest = 0;
        long second = 0;

        for (int num : nums) {
            int value = Math.abs(num);

            if (value >= largest) {
                second = largest;
                largest = value;
            } else if (value > second) {
                second = value;
            }
        }

        return largest * second * 100000;
    }
}