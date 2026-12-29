class Solution {
    public String encode(List<String> strs) {
        StringBuilder results = new StringBuilder();

        for (String str : strs) {
            results.append(str.length()).append("#").append(str);
        }

        return results.toString();
    }

    public List<String> decode(String str) {
        int i = 0;
        List<String> results = new ArrayList<>();

        while (i < str.length()) {
            int j = i;

            while (str.charAt(j) != '#') {
                j++;
            }

            int length = Integer.parseInt(str.substring(i, j));

            i = j + 1;

            results.add(str.substring(i, i + length));

            i += length;
        }

        return results;
    }
}
