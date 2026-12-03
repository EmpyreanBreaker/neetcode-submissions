class Solution {
    /**
     * @param {string[]} strs
     * @return {string}
     */
    longestCommonPrefix(strs) {
        const first = strs[0];

        for (let i = 0; i < first.length; i++) {
            for (let j = 1; j < strs.length; j++) {
                if (i >= strs[j].length || strs[j].charAt(i) !== first.charAt(i)) {
                    return first.substring(0, i);
                }
            }
        }

        return first;
    }
}
