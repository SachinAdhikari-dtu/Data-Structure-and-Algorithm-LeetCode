class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {

        HashMap<Integer,Integer> map=new HashMap<>();
        int i =0;
        for(;i<nums.length;i++){
            map.put(nums[i],i);
        }

        i=0;
        for(;i<operations.length;i++){
            if(map.containsKey(operations[i][0])){
                map.put(operations[i][1],map.get(operations[i][0]));
                map.remove(operations[i][0]);
            }
        }
       
       for(Integer x:map.keySet()){
        nums[map.get(x)]=x;
       }return  nums;


   

    }
}