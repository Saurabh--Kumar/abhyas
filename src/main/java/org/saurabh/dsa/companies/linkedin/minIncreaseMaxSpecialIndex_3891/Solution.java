package org.saurabh.dsa.companies.linkedin.minIncreaseMaxSpecialIndex_3891;

public class Solution {
    public long minIncrease(int[] nums) {
        int[][] dp = new int[nums.length][2];
        if(nums.length <=2){
            return 0;
        }
        if(nums.length == 3){
            return Math.max(nums[0], nums[2])-nums[1] + 1;
        }

        long minIncrease = 0;
        long maxIndices = 0;


        dp[0][0] = dp[0][1] = dp[nums.length-1][0] = dp[nums.length-1][1] =0;
        dp[1][0] = Math.max(nums[0], nums[2])-nums[1] + 1;
        dp[1][1] = 1;
        dp[2][0] = dp[0][0] + Math.max(nums[1], nums[3])-nums[2] + 1;
        dp[2][1] = dp[0][1] +1;

        for(int i = 3; i < nums.length-1; i++){
            dp[i][0] = dp[i-2][0] + Math.max(nums[i-1], nums[i+1])-nums[i] + 1;
            dp[i][1] = dp[i-2][1] + 1;

            if(maxIndices <= dp[i][1]){
                minIncrease = Math.min(minIncrease, dp[i][0]);
            }
        }
        return minIncrease;
    }
}
