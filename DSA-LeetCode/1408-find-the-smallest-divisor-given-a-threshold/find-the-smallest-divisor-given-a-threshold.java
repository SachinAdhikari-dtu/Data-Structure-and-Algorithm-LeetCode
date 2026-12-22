class Solution {

    public int helper(int arr[] , int n ){
        if(n==0)return Integer.MAX_VALUE;
        int ans=0;
        for(int i= 0 ; i < arr.length ; i++){
            int curr= arr[i];

            if(curr%n==0){
                ans+=(curr/n);
            }else{
                ans+=((curr/n)+1);
            }
        }
        return ans;
    }
    public int smallestDivisor(int[] nums, int k) {
        int max=0;
        for(int i= 0 ; i < nums.length ; i++)max=Math.max(max,nums[i]);

        int s=0;
        int e=max;

        int ans=-1;

        while( s <= e){
            int m = s + (e-s)/2;

            int val= helper(nums,m);

            if(k >= val){
                ans=m;
                e=m-1;
            }else{
                s=m+1;
            }
        }

        if(ans != -1)return ans;
        return -1;

    }
}