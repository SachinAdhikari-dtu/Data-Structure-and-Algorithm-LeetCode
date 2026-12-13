class Solution {
    public int climbStairs(int n) {
        int arr[]=new int[n+1];
        Arrays.fill(arr,-1);
        return helper(arr,n);
    }

    int helper(int arr[] , int n){
        if(n==0 || n==1)return 1;
        if(arr[n]!=-1)return arr[n];
        arr[n]=helper(arr,n-1)+helper(arr,n-2);
        return arr[n];
    }
}