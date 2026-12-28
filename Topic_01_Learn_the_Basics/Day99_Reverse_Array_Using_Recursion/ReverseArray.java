package Topic_01_Learn_the_Basics.Day99_Reverse_Array_Using_Recursion;

public class ReverseArray {
    public int[] reverseArray(int[] nums) {
        return reverse(nums,0,nums.length-1);
    }
    public int[] reverse(int []nums,int index1,int index2){
        if(index1>=index2){
            return nums;
        }
        int temp=nums[index1];
        nums[index1]=nums[index2];
        nums[index2]=temp;
        return reverse(nums,++index1,--index2);
    }
}
