class Solution {
    public void sortColors(int[] nums) {
        int low = 0, mid = 0, high = nums.length - 1;

        while (mid <= high) {
            if (nums[mid] == 0) {
                swap(low, mid, nums);
                low++;
                mid++;
            } else if (nums[mid] == 1) {
                mid++;
            } else {
                swap(mid, high, nums);
                high--;
            }
        }
    }

    private void swap(int idx, int idx2, int[] nums) {
        int tmp = nums[idx];
        nums[idx] = nums[idx2];
        nums[idx2] = tmp;
    }
}