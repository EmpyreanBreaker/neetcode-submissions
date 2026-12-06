class Solution {
    /**
     * @param {number[]} nums
     * @return {number}
     */
    majorityElement(nums) {
        const myMap = new Map();
        const majority = Math.floor(nums.length / 2);

        for (const num of nums) {
            const count = (myMap.get(num) || 0) + 1;
            myMap.set(num, count);

            if (count > majority) {
                return num;
            }
        }

        return -1;
    }
}
