class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs) {
        const myMap = new Map();

        for (const str of strs) {
            const count = new Array(26).fill(0);

            for (let i = 0; i < str.length; i++) {
                count[str.charCodeAt(i) - 97]++;
            }

            const key = count.join("#");

            if (!myMap.has(key)) {
                myMap.set(key, []);
            }

            myMap.get(key).push(str);
        }

        return Array.from(myMap.values());
    }
}
