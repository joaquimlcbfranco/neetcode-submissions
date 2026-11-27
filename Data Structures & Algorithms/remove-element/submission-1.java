class Solution {
    public int removeElement(int[] nums, int val) {
        int indexToWrite = 0;
        int validCount = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                validCount++;

                if (nums[indexToWrite] == val) {
                    nums[indexToWrite] = nums[i];
                    nums[i] = val;
                }

                indexToWrite++; 
            }
        }

        return validCount;
    }
}