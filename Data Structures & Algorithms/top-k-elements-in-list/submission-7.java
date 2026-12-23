class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // build a frequency map
        HashMap<Integer, Integer> counts = new HashMap<>();
        // fill the map
        for (int num : nums) {
            counts.put(num, counts.getOrDefault(num, 0) + 1);
        }

        // create and build the buckets
        List<List<Integer>> buckets = new ArrayList<>();
        for (int i = 0; i < nums.length + 1; i++) {
            buckets.add(new ArrayList<>());
        }

        // fill in the bucket based on frequency with the right nums
        for (Map.Entry<Integer, Integer> entry : counts.entrySet()) {
            int num = entry.getKey();
            int frequency = entry.getValue();

            buckets.get(frequency).add(num);
        }

        // create the output array
        int[] results = new int[k];
        int index = 0;

        // fill in the output array
        for (int i = buckets.size() - 1; i > 0; i--) {
            for (int num : buckets.get(i)) {
                results[index++] = num;

                if (index == k) {
                    return results;
                }
            }
        }

        // return
        return results;
    }
}
