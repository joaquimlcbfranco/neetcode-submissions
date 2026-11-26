class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> unique = new HashMap<>();
        int[] aux = new int[2];

        for (int i = 0; i < nums.length; i++) {
            unique.putIfAbsent(nums[i], i);
        }

        for (int i = 0; i < nums.length; i++) {
            int toFind = target - nums[i];
            if (unique.containsKey(toFind)) {
                aux[0] = i;
                aux[1] = unique.get(toFind);
            }
        }

        Arrays.sort(aux);
        return aux;
    }
}
