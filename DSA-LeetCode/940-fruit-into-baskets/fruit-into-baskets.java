class Solution {
    public int totalFruit(int[] arr) {
        int l = 0;

        HashMap<Integer,Integer> map = new HashMap<>();
        int ans = 0;
        for(int r = 0 ; r < arr.length ; r++ ){
            int curr = arr[r];
           
            map.put(curr,map.getOrDefault(curr,0)+1);

            while(map.size() > 2){
                int prev=arr[l];
                
                int f = map.get(prev);
                if(f==1){
                    map.remove(prev);
                }else{
                    map.put(prev,f-1);
                }
                l++;
            }

            ans=Math.max(ans,r-l+1);

        }
        return ans;
    }
}