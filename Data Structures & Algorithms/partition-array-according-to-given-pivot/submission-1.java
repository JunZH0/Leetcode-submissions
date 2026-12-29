class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        int smallerCount = 0, equalCount = 0;

        for (int num : nums) {
            if (num < pivot) {
                smallerCount++;
            } else if (num == pivot) {
                equalCount++;
            }
        }

        int low = 0;
        int mid = smallerCount;
        int high = smallerCount + equalCount;
        int[] res = new int[nums.length];

        for (int num : nums) {
            if (num < pivot) {
                res[low] = num;
                low++;
            } else if (num == pivot) {
                res[mid] = num;
                mid++;
            } else {
                res[high] = num;
                high++;
            }
        }
        return res;
    }
}
