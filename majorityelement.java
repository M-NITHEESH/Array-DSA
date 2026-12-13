class Solution {
    public int majorityElement(int[] nums) {
        Map<Integer,Integer> map=new HashMap<>();
        for(int i:nums){
            if(map.containsKey(i)){
                map.put(i,map.get(i)+1);
            }else{
                map.put(i,1);

            }
        }
        int maxkey=0;
        int maxvalue=0; 
        for (Map.Entry<Integer, Integer> val : map.entrySet()) {
            if(maxvalue<val.getValue()){
                maxkey=val.getKey();
                maxvalue=val.getValue();
            }
        }
        return maxkey;
    }
}