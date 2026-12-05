class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> myMap = new HashMap<>();

        for (String str : strs) {
            int[] count = new int[26];

            for (char ch : str.toCharArray()) {
                count[ch - 'a']++;
            }

            String key = Arrays.toString(count);

            if (!myMap.containsKey(key)) {
                myMap.put(key, new ArrayList<>());
            }

            myMap.get(key).add(str);
        }

        return new ArrayList<>(myMap.values());
    }
}
