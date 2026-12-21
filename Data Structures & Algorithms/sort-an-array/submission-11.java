class Solution {
    public int[] sortArray(int[] nums) {
        if (nums.length <= 1) {
            return nums;
        }

        int mid = nums.length / 2;
        int[] left = this.sortArray(Arrays.copyOfRange(nums, 0, mid));
        int[] right = this.sortArray(Arrays.copyOfRange(nums, mid, nums.length));

        return merge(left, right);
    }

    public int[] merge(int[] left, int[] right) {
        int[] results = new int[left.length + right.length];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < left.length && j < right.length) {
            if (left[i] < right[j]) {
                results[k++] = left[i++];
            } else {
                results[k++] = right[j++];
            }
        }
        while (i < left.length) {
            results[k++] = left[i++];
        }

        while (j < right.length) {
            results[k++] = right[j++];
        }
        return results;
    }
}