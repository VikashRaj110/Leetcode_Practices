class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max = 0, ones = 0;
        for(int x: nums){
            if(x==1){
                ones++;
                max = Math.max(max, ones);
            }else ones = 0;
        }
        return max;
    }
}