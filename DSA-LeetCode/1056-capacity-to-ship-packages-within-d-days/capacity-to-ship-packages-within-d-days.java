class Solution {
    public int shipWithinDays(int[] arr, int days) {
       
       int sum=0;
        int ans=Integer.MAX_VALUE;
       int s = 0 ;

       for(int i=  0 ; i < arr.length ; i++)sum+=arr[i];

        int e=sum;

        while( s <=e ){
            int m= s + (e-s)/2;
            int c=helper(arr,m);

            if( c > days){
                s=m+1;
            }else{
                e=m-1;
                ans=Math.min(ans,m);
            }

        }

        return ans;

    }

    int helper(int arr[] , int d){
        int ans =1;
        int val=d;

        for(int i= 0 ; i < arr.length ; i++){
            if(arr[i] > d )return Integer.MAX_VALUE;

            if(arr[i]<=val){
                val-=arr[i];
            }else{
                ans++;
                val=d-arr[i];
            }
        }
        return ans;
    }
}