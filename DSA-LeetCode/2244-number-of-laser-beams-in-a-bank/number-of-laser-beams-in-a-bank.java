class Solution {
    public int numberOfBeams(String[] bank) {
        int arr[]=new int[bank.length];

        for(int i = 0 ; i < arr.length ; i++){
            String str = bank[i];
            int curr=0;
            for(int j = 0 ; j < str.length() ; j++){
                if(str.charAt(j)=='1')curr++;
            }
            arr[i]=curr;
        }
        int ans=0;

        int i= 0;
        while( i < arr.length){
            if(arr[i]==0)i++;
            else break;
        }

        int p=i;
        i++;

        while( i < arr.length){
            while( i < arr.length){
            if(arr[i]==0)i++;
            else break;

            }

           if( i < arr.length) ans+=(arr[p]*arr[i]);
            p=i;
            i++;
        }
        return ans;
        
    }
}