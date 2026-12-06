package Topic_01_Learn_the_Basics.Day77_Insertion_Sort_Using_Recursion;

public class InsertionSortUsingRecursion {
    public int[] insertionSort(int[] nums) {
        sort(nums,0);
        return nums;
    }
    public void sort(int []nums,int i){
        if(i==nums.length-1){
            return;
        }
        for(int j=i+1;j>0;j--){
            if(nums[j]<nums[j-1]){
                int temp=nums[j];
                nums[j]=nums[j-1];
                nums[j-1]=temp;
            }
        }
        sort(nums,i+1);
    }
}
