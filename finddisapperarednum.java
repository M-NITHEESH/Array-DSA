class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        HashSet<Integer> set=new HashSet<>();
        for(int i:nums){
            set.add(i);
        }
        List<Integer> list1= new ArrayList<>();
        for(int j=1;j<=nums.length;j++){
            if(!set.contains(j)){
                list1.add(j);
            }
        }
        return list1;
    }
}