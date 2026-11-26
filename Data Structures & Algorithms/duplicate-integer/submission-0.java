class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> counted = new HashMap<>();

        for (int num : nums) {
            if (counted.containsKey(num)) {
                return true;
            }

            counted.put(num, 1);
        }

        return false;
    }
}