class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> count = new HashMap<>();

        for (int num : nums) {
            count.put(num, (count.getOrDefault(num, 0)) + 1);
        }

        List<List<Integer>> bucket = new ArrayList<>();

        for (int i = 0; i < nums.length + 1; i++) {
            bucket.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();

            bucket.get(frequency).add(num);
        }

        int[] result = new int[k];
        int index = 0;
        for (int i = nums.length; i >= 0; i--) {
            for (int num : bucket.get(i)) {
                result[index++] = num;
            }

            if (index == k) {
                return result;
            }
        }

        return new int[] {-1, -1};
    }
}
