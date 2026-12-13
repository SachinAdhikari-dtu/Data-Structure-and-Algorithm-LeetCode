class Solution {
    public int maxScore(int[] arr, int k) {
        int ans=0;
        int curr=0;
        int sum=0;
        for(int i= 0 ; i < arr.length ; i++)sum+=arr[i];
        for(int i =0 ; i < arr.length-k ; i++){
            curr+=arr[i];
        }
        ans=Math.max(ans,sum-curr);
        int index=0;

        for(int i = arr.length-k ; i < arr.length ; i++){
            curr-=arr[index];
            curr+=arr[i];
            index++;
            ans=Math.max(ans,sum-curr);
        }
        return ans;
    }
}