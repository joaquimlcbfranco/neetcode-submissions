class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int count = 0;
        int highestCount = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 1) {
                count++;
                continue;
            }

            if (nums[i] == 0)
            {
                highestCount = Math.max(highestCount, count);
                count = 0;
                continue;
            }

        }

        return Math.max(highestCount, count);
    }
}