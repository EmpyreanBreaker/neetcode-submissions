class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        const count = new Map();

        for (const num of nums) {
            count.set(num, (count.get(num) || 0) + 1);
        }

        const bucket = Array.from({ length: nums.length + 1 }, () => []);

        for (const [num, frequency] of count) {
            bucket[frequency].push(num);
        }

        const result = [];

        for (let i = bucket.length - 1; i > 0; i--) {
            for (const num of bucket[i]) {
                result.push(num);

                if (result.length === k) {
                    return result;
                }
            }
        }

        return result;
    }
}
