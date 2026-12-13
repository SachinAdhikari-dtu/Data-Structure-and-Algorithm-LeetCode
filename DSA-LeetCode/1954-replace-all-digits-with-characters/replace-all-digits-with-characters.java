class Solution {
    public String replaceDigits(String s) {
        

        StringBuilder sb = new StringBuilder();

        for(int i = 0 ; i < s.length() ; i++){
            int curr=(s.charAt(i)-'0');
            if(curr <=9 && curr >=0){
               
                sb.append((char)(s.charAt(i-1)+curr));
                
            }else{
                sb.append(s.charAt(i));
            }
        }
        return sb.toString();
    }
}