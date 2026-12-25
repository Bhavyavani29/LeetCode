class Solution {
    public int[] arrayRankTransform(int[] arr) {
        int n = arr.length;
        int[] A = new int[n];
        for (int i = 0; i < n; i++) {
            A[i] = arr[i];
        }
        Arrays.sort(A);
        HashMap<Integer, Integer> rank = new HashMap<>();
        int currentRank = 1;
        for (int num : A) {
            if (!rank.containsKey(num)) {
                rank.put(num, currentRank++);
            }
        }
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rank.get(arr[i]);
        }
        return arr;
    }
}