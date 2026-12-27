class Solution {
    public int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        HashSet<Integer> hs = new HashSet<>();
        int sumA = 0, sumB = 0;
        for(int numA : aliceSizes){
            sumA += numA;
        }
        for(int numB : bobSizes){
            sumB += numB;
            hs.add(numB);
        }
        int diff = (sumA - sumB) / 2;
        for(int numA : aliceSizes){
            int targetB = numA - diff;
            if (hs.contains(targetB)) {
                return new int[]{numA, targetB};
            }
        }
        return new int[]{};
    }
}