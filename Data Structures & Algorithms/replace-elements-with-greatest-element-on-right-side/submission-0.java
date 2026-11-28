class Solution {
    public int[] replaceElements(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxSoFar = -1;
            for (int j = arr.length - 1; j > i; j--) {
                if (arr[j] > maxSoFar) {
                    maxSoFar = arr[j];
                }
            }

            arr[i] = maxSoFar;
        }

        arr[arr.length - 1] = -1;

        return arr;
    }
}