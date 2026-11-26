class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> count = new HashMap<>();

        for (Integer num : nums) {
            count.putIfAbsent(num, 0);

            if (count.containsKey(num)) {
                count.put(num, count.get(num) + 1);
            }
        }

        List<Integer>[] bucket = new List[nums.length + 1];

        for (int i = 0; i < bucket.length; i++) {
            bucket[i] = new ArrayList<>();
        }

        for (Integer key : count.keySet()) {
            System.out.println(count.get(key));
            bucket[count.get(key)].add(key);
        }
        
        int[] res = new int[k];

        int currIndex = 0;
        for (int i = bucket.length - 1; i > 0 && currIndex < k; i--) {
            for (int n : bucket[i]) {
                res[currIndex] = n;
                currIndex++;
            }

            if (currIndex > k) {
                return res;
            }
        }

        return res;
    }
}
