class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        if (s.length !== t.length) {
            return false;
        }

        const frequencyArray = Array.from({ length: 26 }).fill(0);

        for (let i = 0; i < s.length; i++) {
            frequencyArray[s.charCodeAt(i) - 97]++;
            frequencyArray[t.charCodeAt(i) - 97]--;
        }

        for (let i = 0; i < frequencyArray.length; i++) {
            if (frequencyArray[i] >= 1) {
                return false;
            }
        }

        return true;
    }
}
