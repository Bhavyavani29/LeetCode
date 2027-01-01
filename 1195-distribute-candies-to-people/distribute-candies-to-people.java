class Solution {
    public int[] distributeCandies(int candies, int num_people) {
        int []result = new int[num_people];
        int x = 1, sum = 0, i = 0;
        while(sum < candies){
            if(i == num_people){
                i = 0;
            }
            if(x <= candies - sum){
                result[i] = result[i] + x;
                sum = sum + x;
                i++;
                x++;
            }
            else{
                result[i] = result[i] + candies - sum;
                sum += candies - sum;
            }
        }
        return result;
    }
}