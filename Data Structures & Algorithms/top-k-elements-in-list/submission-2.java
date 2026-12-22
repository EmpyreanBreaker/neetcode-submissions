class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> counts = new HashMap<>();

        for (int num : nums) {
            counts.put(num, (counts.getOrDefault(num, 0) + 1));
        }

        List<List<Integer>> buckets = new ArrayList<>();

        for (int i = 0; i < nums.length + 1; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();

            buckets.get(frequency).add(num);
        }

        int[] results = new int[k];
        int index = 0;

        for (int i = buckets.size() - 1; i > 0; i--) {
            for (int num : buckets.get(i)) {
                results[index] = num;
                index++;
            }

            if (index == k) {
                return results;
            }
        }

        return new int[]{-1, -1};
    }
}
