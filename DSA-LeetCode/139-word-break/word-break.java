class Solution {
            HashMap<String,Integer> map = new HashMap<>();

    public boolean wordBreak(String s, List<String> wordDict) {
        return helper(s,wordDict,"");
    }
    boolean helper(String str ,List<String> l , String ans  ){
        if(ans.equals(str)){
            return true;
        }
        if(ans.length() > str.length() || !str.startsWith(ans)){
            map.put(ans,0);
            return false;
        }
        if(map.containsKey(ans))return map.get(ans)==1;
        boolean curr = false;

        for(int i = 0 ; i < l.size() ; i++){
            curr=curr||helper(str,l,ans+l.get(i));
        }
        if(curr) map.put(ans,1);
        else map.put(ans,0);
        return curr;
    }
}