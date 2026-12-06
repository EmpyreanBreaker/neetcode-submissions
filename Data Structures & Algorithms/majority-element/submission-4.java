class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer, Integer> myMap = new HashMap<>();
        int majority = nums.length / 2;

        for (int num : nums) {
            int count = myMap.getOrDefault(num, 0) + 1;
            myMap.put(num, count);

            if (count > majority) {
                return num;
            }
        }

        return -1;
    }
}