class Solution {
    public int removeDuplicates(int[] nums) {
        int k=1;
        int count=0;
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[k-1]){
                nums[k]=nums[i];
                k++;
                count=0;
            }else {
                if(count<1){
                    nums[k]=nums[i];
                    k++;
                    count++;
                }

            }
        }
        return k;
        
    }
}