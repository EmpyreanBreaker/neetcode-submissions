class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        const counts = new Map();
        const buckets = Array.from({ length: nums.length + 1 }, () => []);

        for (const num of nums) {
            counts.set(num, (counts.get(num) || 0) + 1);
        }

        for (const [num, frequency] of counts) {
            buckets[frequency].push(num);
        }

        const results = [];

        for (let i = buckets.length - 1; i >= 0; i--) {
            for (const num of buckets[i]) {
                results.push(num);
            }

            if (results.length === k) {
                return results;
            }
        }

        return [];
    }
}
