class Solution {
    public int lengthOfLongestSubstring(String s) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int low=0;
        
        int ans=0;

        for(int r = 0 ; r < s.length() ;  r++){
            int curr = s.charAt(r);
            map.put(curr,map.getOrDefault(curr,0)+1);

            while(map.getOrDefault(curr,0) > 1){
                int prev=s.charAt(low);
                int f = map.get(prev);
                if(f==1)map.remove(prev);
                else  map.put(prev,map.getOrDefault(prev,0)-1);
                low++;
            }
            map.put(curr,1);
            ans=Math.max(ans,r-low+1);
        }

        return ans;
        
    }
}