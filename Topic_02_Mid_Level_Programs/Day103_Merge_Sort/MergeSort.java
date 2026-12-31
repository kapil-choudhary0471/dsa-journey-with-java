package Topic_02_Mid_Level_Programs.Day103_Merge_Sort;

public class MergeSort {
    public int[] mergeSort(int[] nums) {
        if(nums.length<=1){
            return nums;
        }

        return divide(nums, 0, nums.length-1);
    }
    public int[] divide(int[] nums, int low, int high){
        if(low>=high){
            return nums;
        }
        int mid=low+((high-low)/2);

        int nums1[]=new int[mid-low+1];
        int nums2[]=new int[high-mid];
        int merge[]=new int[nums.length];
        int i=0;
        int j=low;
        while(j<=mid){
            nums1[i++]=nums[j];
            j++;
        }
        i=0;
        j=mid+1;
        while(j<=high){
            nums2[i++]=nums[j];
            j++;
        }
        
        nums1=divide(nums1,0,nums1.length-1);
        
        nums2=divide(nums2,0,nums2.length-1);
        return merge(merge,nums1,nums2);
    }
    public int[] merge(int[] merge,int[] nums1,int[] nums2){
        int i=0;
        int j=0;
        int k=0;
        while(k<=merge.length-1){
            if(i>=nums1.length){
                merge[k++]=nums2[j++];
            }else if(j>=nums2.length){
                merge[k++]=nums1[i++];
            }else{
                if(nums1[i]<=nums2[j]){
                    merge[k++]=nums1[i++];
                }else{
                    merge[k++]=nums2[j++];
                }
            }
        }
        return merge;
    }
}
