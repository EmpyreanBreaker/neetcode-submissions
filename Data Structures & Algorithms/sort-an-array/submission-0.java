
class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;

        // Phase 1: Build a Max-Heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            siftDown(nums, i, n);
        }

        // Phase 2: Repeatedly extract the maximum
        for (int end = n - 1; end > 0; end--) {
            // Swap root with last heap element
            int temp = nums[0];
            nums[0] = nums[end];
            nums[end] = temp;

            // Repair remaining heap
            siftDown(nums, 0, end);
        }

        return nums;
    }

    private void siftDown(int[] nums, int root, int heapSize) {
        while (true) {
            int left = 2 * root + 1;
            int right = 2 * root + 2;
            int largest = root;

            // Compare left child
            if (left < heapSize && nums[left] > nums[largest]) {
                largest = left;
            }

            // Compare right child
            if (right < heapSize && nums[right] > nums[largest]) {
                largest = right;
            }

            // Stop when heap property is satisfied
            if (largest == root) {
                break;
            }

            // Swap parent with larger child
            int temp = nums[root];
            nums[root] = nums[largest];
            nums[largest] = temp;

            // Continue downward
            root = largest;
        }
    }
}
