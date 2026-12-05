package Topic_01_Learn_the_Basics.Day76_Bubble_Sort_Using_Recursion;

public class BubbleSortUsingRecursion {
    public int[] bubbleSort(int[] nums) {
        sort(nums,nums.length-1);
        return nums;
    }
    public void sort(int[] nums,int i){
        if(i==0){
            return;
        }
        for(int j=0;j<i;j++){
            if(nums[j]>nums[j+1]){
                int temp=nums[j];
                nums[j]=nums[j+1];
                nums[j+1]=temp;
            }
        }
        sort(nums,i-1);
    }
}
