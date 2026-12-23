class Solution {
    /**
     * @param {number[]} nums
     * @param {number} k
     * @return {number[]}
     */
    topKFrequent(nums, k) {
        // create and fill the frequency map
        const counts = new Map();
        for (const num of nums) {
            counts.set(num, (counts.get(num) || 0) + 1);
        }

        // create and fill our buckets
        const buckets = Array.from({ length: nums.length + 1 }, () => []);

        // fill the relevant bucket of buckets
        for (const [num, frequency] of counts) {
            buckets[frequency].push(num);
        }

        // fill and return the output
        const results = [];
        for (let i = buckets.length - 1; i > 0; i--) {
            for (const num of buckets[i]) {
                results.push(num);
                if (results.length === k) {
                    return results;
                }
            }
        }
        return results;
    }
}
