package Topic_01_Learn_the_Basics.Day78_Intersection_of_Two_Arrays;

import java.util.Arrays;

public class IntersectionArray {
    public int[] intersectionArray(int[] nums1, int[] nums2) {
        int i=0;
        int j=0;
        int size=nums1.length>nums2.length?nums2.length:nums1.length;
        int nums[]=new int[size];
        int k=0;
        while(i!=nums1.length&&j!=nums2.length){
            if(nums1[i]==nums2[j]){
                nums[k++]=nums1[i];
                i++;
                j++;
            }else if(nums1[i]>nums2[j]){
                j++;
            }else{
                i++;
            }
        }
        return Arrays.copyOf(nums,k);
    }
}
