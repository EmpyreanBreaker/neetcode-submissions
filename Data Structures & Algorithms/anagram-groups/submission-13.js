class Solution {
    /**
     * @param {string[]} strs
     * @return {string[][]}
     */
    groupAnagrams(strs) {
        const myMap = new Map();

        for (const str of strs) {
            const count = Array.from({ length: 26 }).fill(0);

            for (const ch of str.split("")) {
                count[ch.charCodeAt(0) - 97]++;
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
