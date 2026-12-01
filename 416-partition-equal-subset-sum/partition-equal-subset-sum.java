class Solution {

    boolean res(int[] arr,int sum,int n,Boolean[][] dp){
        if(sum==0){
            return true;
        }
        if(n==0){
            return false;
        }

        if(dp[n-1][sum]!=null)return dp[n-1][sum];


        if(arr[n-1]<=sum){
            return dp[n-1][sum]=res(arr,sum-arr[n-1],n-1,dp)||res(arr,sum,n-1,dp);
        }
        return dp[n-1][sum]=res(arr,sum,n-1,dp);

    }
    public boolean canPartition(int[] nums) {
        int sum=0;
        for(int num:nums){
            sum+=num;
        }

        if(sum%2!=0){
            return false;
        }
        Boolean[][] dp=new Boolean[nums.length+1][sum+1];

        return res(nums,sum/2,nums.length,dp);

    }
}