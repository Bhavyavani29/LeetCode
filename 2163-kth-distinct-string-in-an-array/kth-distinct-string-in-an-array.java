class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> hm = new HashMap<>();
        for(String str : arr){
            hm.put(str, hm.getOrDefault(str, 0) + 1);
        }
        int t = 0;
        for(String s : arr){
            int val = hm.get(s);
            if(val == 1){
                t++;
                if(t == k)
                    return s;
            }
        }
        return "";
    }
}