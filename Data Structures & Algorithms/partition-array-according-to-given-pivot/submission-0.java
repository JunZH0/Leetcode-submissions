class Solution {
    public int[] pivotArray(int[] nums, int pivot) {
        if (nums == null || nums.length == 0) return new int[0];

        int[] res = new int[nums.length];
        int low = 0;
        int high = res.length - 1;

        for (int i = 0, j = nums.length - 1; i < nums.length; i++, j--) {
            if (nums[i] < pivot) {
                res[low++] = nums[i];
            } 

            if (nums[j] > pivot) {
                res[high--] = nums[j];
            } 
        }

        while (low <= high) {
            res[low] = pivot;
            low++;    
        }
        return res;
    }
}
