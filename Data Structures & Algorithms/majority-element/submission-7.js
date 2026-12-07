class Solution {
    /**
     * @param {number[]} nums
     * @return {number}
     */
    majorityElement(nums) {
        const myMap = new Map();
        const mid = Math.floor(nums.length / 2);

        for (const num of nums) {
            let count = (myMap.get(num) || 0) + 1;
            myMap.set(num, count);

            if (count > mid) {
                return num;
            }
        }

        return -1;
    }
}
