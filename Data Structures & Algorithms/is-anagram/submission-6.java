class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] frequencyArray = new int[26];

        for (int i = 0; i < s.length(); i++) {
            frequencyArray[s.charAt(i) - 97]++;
            frequencyArray[t.charAt(i) - 97]--;
        }

        for (int i = 0; i < frequencyArray.length; i++) {
            if (frequencyArray[i] >= 1) {
                return false;
            }
        }

        return true;
    }
}