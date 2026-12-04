class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, List<String>> myMap = new HashMap<>();

        for (String str : strs) {
            int[] frequency = new int[26];

            for (char c : str.toCharArray()) {
                frequency[c - 'a']++;
            }
            
            String key = Arrays.toString(frequency);

            if (!myMap.containsKey(key)) {
                myMap.put(key, new ArrayList<>());
            }

            myMap.get(key).add(str);
        }

        return new ArrayList<>(myMap.values());
    }
}
