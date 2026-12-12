class Solution {
    public long maxProduct(int[] nums) {
        long first = 0;
        long second = 0;

        for (int num : nums) {
            long value = Math.abs(num);

            if (value > first) {
                second = first;
                first = value;
            } else if (value > second) {
                second = value;
            }
        }

        return first * second * 100000L;
    }
}