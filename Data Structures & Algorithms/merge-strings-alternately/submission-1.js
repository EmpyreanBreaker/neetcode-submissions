class Solution {
    /**
     * @param {string} word1
     * @param {string} word2
     * @return {string}
     */
    mergeAlternately(word1, word2) {
        const results = [];

        const maxLength = Math.max(word1.length, word2.length);

        for (let i = 0; i < maxLength; i++) {
            if (i < word1.length) {
                results.push(word1[i]);
            }

            if (i < word2.length) {
                results.push(word2[i]);
            }
        }

        return results.join("");
    }
}
