package Topic_01_Learn_the_Basics.Day71_Bubble_Sort;

class BubbleSort {
    public int[] bubbleSort(int[] nums) {
        for(int i=nums.length-1;i>0;i--){
            for(int j=0;j<i;j++){
                if(nums[j]>nums[j+1]){
                    int temp=nums[j];
                    nums[j]=nums[j+1];
                    nums[j+1]=temp;
                }
            }
        }
        return nums;
    }
}