class Solution {
    public int longestOnes(int[] nums, int k) {
        //your code goes here
         HashMap<Integer,Integer> map = new HashMap<>();

        int l  = 0;
        int ans = 0;
        int one=0;
        int zero=0;
        for(int r = 0 ; r < nums.length ; r++){
            int curr = nums[r];
            if(curr==1){
                one++;
            }else{
                zero++;
                k--;
            }

            while( k < 0 ){
                int prev=nums[l];
                if(prev==1){
                    one--;
                }else{
                    zero--;
                    k++;
                }
                l++;
            }

            ans=Math.max(ans,one+zero);
        }
        return ans;
    }
}