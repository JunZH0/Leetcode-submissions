class Solution {
    public int majorityElement(int[] nums) {
        if (nums == null || nums.length == 0) return 0;

        int count = 0, candidate = nums[0];

        for (int num : nums) {
            if (candidate == num) {
                count++;
            } else {
                count--;
            }
            if (count == 0) {
                candidate = num;
                count = 1;
            } 
        }
        return candidate;
    }
}