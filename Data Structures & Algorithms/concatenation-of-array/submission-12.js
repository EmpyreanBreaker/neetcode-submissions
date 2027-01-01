class Solution {
    /**
     * @param {number[]} nums
     * @return {number[]}
     */
    getConcatenation(nums) {
        let n = nums.length;
        const results = [];

        for (let i = 0; i < n; i++) {
            results[i] = nums[i];
            results[i + n] = nums[i];
        }

        return results;
    }
}
