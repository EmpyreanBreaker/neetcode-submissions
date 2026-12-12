class Solution {
    /**
     * @param {character[]} s
     * @return {void} Do not return anything, modify s in-place instead.
     */
    reverseString(s) {
        let right = s.length - 1;
        for (let left = 0; left < right; left++) {
            let temp = s[left];
            s[left] = s[right];
            s[right] = temp;
            right--;
        }
    }
}
