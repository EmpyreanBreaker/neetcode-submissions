class Solution {
    /**
     * @param {string[]} strs
     * @return {string}
     */
    encode(strs) {
        const results = [];
        for (const str of strs) {
            results.push(str.length, "#", str);
        }
        return results.join("");
    }

    /**
     * @param {string} str
     * @returns {string[]}
     */
    decode(str) {
        const result = [];
        let i = 0;

        while (i < str.length) {
            let j = i;

            while (str[j] != "#") {
                j++;
            }

            const length = Number(str.slice(i, j));

            i = j + 1;

            result.push(str.slice(i, i + length));

            i += length;
        }

        return result;
    }
}
