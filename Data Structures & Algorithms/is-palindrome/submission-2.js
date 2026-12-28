class Solution {
    /**
     * @param {string} s
     * @return {boolean}
     */
    isPalindrome(s) {
        let left = 0;
        let right = s.length - 1;

        while (left < right) {
            if (!this.isAlphaNumeric(s[left])) {
                left++;
            } else if (!this.isAlphaNumeric(s[right])) {
                right--;
            } else {
                if (s[left].toLowerCase() !== s[right].toLowerCase()) {
                    return false;
                }

                left++;
                right--;
            }
        }

        return true;
    }

    isAlphaNumeric(char) {
        return (
            (char >= "a" && char <= "z") ||
            (char >= "A" && char <= "Z") ||
            (char >= "0" && char <= "9")
        );
    }
}
