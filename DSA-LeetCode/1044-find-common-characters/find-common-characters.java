class Solution {

    public static String check(int arr[] , int arr2[], String str , String str2){
        StringBuilder sb = new StringBuilder();
        
        for(int i=0 ; i< str.length() ; i++){
            arr[str.charAt(i)-'a']++;
        }
         for(int i=0 ; i< str2.length() ; i++){
            arr2[str2.charAt(i)-'a']++;
        }

        int i =-1 ;
        while(i++ < 25){
           
            int f=Math.min(arr[i],arr2[i]);
            char val=(char)(i+'a');
            while(f > 0){
                sb.append(val);
                f--;
            }
            
            
        }
        i=0;
        for( ; i < 26 ; i++){
            arr[i]=0;
            arr2[i]=0;
        }

    return sb.toString();


    }

    public List<String> commonChars(String[] words) {
        String str=words[0];

        int arr[]=new int[26];
        int arr2[]=new int[26];

        int i=1;
        while(i < words.length){
           str= check(arr,arr2,str,words[i++]);
        }

        List<String> l = new ArrayList<>();
        i=0;
        for( ; i < str.length() ; i++){
            l.add(Character.toString(str.charAt(i)));
        }
        Collections.sort(l);
        return l;

    }
}