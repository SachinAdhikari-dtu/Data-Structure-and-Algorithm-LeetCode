class Solution {
    public int minDeletion(String s, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();

        for(int i=  0 ; i < s.length() ; i++){
            int curr=s.charAt(i)-'a';
            map.put(curr,map.getOrDefault(curr,0)+1);
        }
        PriorityQueue<int[]> q = new PriorityQueue<>((a,b)->Integer.compare(a[1],b[1]));

        for(Integer x : map.keySet()){
            int f=map.get(x);
            q.offer(new int[]{x,f});
        }
            int ans=0;
        while(q.size() > k){
            ans+=q.poll()[1];
        }
        return ans;
    }
}