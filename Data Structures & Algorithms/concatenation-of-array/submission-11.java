class Solution {
    public int[] getConcatenation(int[] nums) {
        int n = nums.length;
        int[] results = new int[n * 2];

        for (int i = 0; i < n; i++) {
            results[i] = nums[i];
            results[i + n] = nums[i];
        }

        return results;
    }
}