class Solution {
    public int minPairSum(int[] nums) {
        int s =0;
        int e= nums.length-1;
        Arrays.sort(nums);
        int ans=0;
        while(s<e){
            int curr = nums[s]+nums[e];
            ans=Math.max(ans,curr);
            s++;
            e--;
        }
        return ans;
    }
}