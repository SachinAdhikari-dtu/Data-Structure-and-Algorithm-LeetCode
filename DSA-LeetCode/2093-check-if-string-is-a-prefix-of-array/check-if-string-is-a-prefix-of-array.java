class Solution {
    public boolean isPrefixString(String s, String[] arr) {
        StringBuilder sb= new StringBuilder();

        for(int i =0 ; i < arr.length ; i++){
            sb.append(arr[i]);
            String str=sb.toString();
            if(str.equals(s))return true;
            if(str.length() > s.length())return false;
        }
        return false;
    }
}