class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        return helper(nums,0,target);

    }
    int helper(int arr[] , int i , int k){
        if(k == 0 && i == arr.length)return 1;
        if(i>=arr.length)return 0;

        return helper(arr,i+1,k+arr[i])+helper(arr,i+1,k-arr[i]);
    }
}