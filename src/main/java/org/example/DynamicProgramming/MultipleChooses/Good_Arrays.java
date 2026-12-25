package org.example.DynamicProgramming.MultipleChooses;

import java.util.Arrays;

class Good_Arrays {
    public int countGoodArrays(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n+1][102];
        for(int d[]: dp){
            Arrays.fill(d, -1);
        }
        return helper(nums, 0, -1, dp);
    }

    public int helper(int nums[], int idx, int prev, int dp[][]){
        if(idx == nums.length){
            return 1;
        }

        if(dp[idx][prev+1] != -1){
            return dp[idx][prev+1];
        }

        int cnt = 0;
        for(int i = 1; i <= nums[idx]; i++){
            if(prev == -1 || Math.abs(prev -i) <= 1){
                cnt = (cnt + helper(nums, idx+1, i, dp)) % 1_000_000_007;
            }
        }

        return dp[idx][prev+1] = cnt;
    }

    // Tabulation
    public int countGoodArrays2(int[] nums) {
        int n = nums.length;
        int dp[][] = new int[n+1][102];
        for(int i = 0; i < 102; i++){
            dp[n][i] = 1;
        }

        for(int idx = n-1; idx >= 0; idx--){
            for(int prev = 0; prev <= 100; prev++){
                int cnt = 0;
                int lo = prev == 0 ? 1 : Math.max(1, prev -1);
                int hi = prev == 0 ? nums[idx] : Math.min(nums[idx], prev+1);
                for(int i = lo; i <= hi; i++){
                    cnt = (cnt + dp[idx+1][i]) % 1_000_000_007;
                }
                dp[idx][prev] = cnt;
            }
        }

        return dp[0][0];
    }
}