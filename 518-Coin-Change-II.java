class Solution {
    public int change(int amount, int[] coins) {
        int n= coins.length;
        int [][] dp= new int [n][amount+1];
        for(int [] i:dp){
            Arrays.fill(i,-1);
        }
        return  solve(0,amount,coins,dp);
    }
    public int solve(int i,int amt, int [] coins, int [][] dp){
        if(amt==0)return 1;
        if(i==coins.length)return 0;
        if(dp[i][amt]!= -1)return dp[i][amt];
        int take=0;
        if(coins[i]<=amt){
            take= solve(i,amt-coins[i],coins,dp);
        }
        int notake= solve(i+1,amt,coins,dp);

        return dp[i][amt]=take+notake;
    }
}