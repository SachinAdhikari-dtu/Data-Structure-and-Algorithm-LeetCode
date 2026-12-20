class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i =0 ; i < nums.length ; i++){
            map.put(nums[i], map.getOrDefault(nums[i],0)+1);

        }
        int ans=0;

        for(Integer x : map.keySet()){
            ans+=(map.get(x)-1);
        }
        return ans;
    }
}