class Solution {
    public int findClosestNumber(int[] nums) {
        int closest = nums[0];
        int minDist = Math.abs(nums[0]);
        for (int n : nums) {
            int value = Math.abs(n);
            if (value < minDist || (value == minDist && n > closest)) {
                closest = n;
                minDist = value;
            }
        }
        return closest;
    }
}