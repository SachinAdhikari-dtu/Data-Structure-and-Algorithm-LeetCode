class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> l) {
        int arr[]=new int[101];
        List<Integer> list = new ArrayList<>();
        Arrays.fill(arr,0);

        for(int i = 0  ; i < l.size() ; i++){
            arr[l.get(i)]++;
        }
        for(int i  = 0  ; i < arr.length ; i++){
            if(arr[i]!=0 && arr[i]%2!=0)list.add(i);
        }
        return list;
    }
}