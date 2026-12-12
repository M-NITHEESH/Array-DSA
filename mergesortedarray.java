import java.util.Arrays;

public class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        
        int pos=nums1.length-n;
        int j=0;
        for(int i=pos;i<nums1.length;i++){
            nums1[i]=nums2[j];
            j++;


        }
        Arrays.sort(nums1);
        
    }
} {
    
}
