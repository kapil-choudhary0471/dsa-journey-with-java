package Topic_01_Learn_the_Basics.Day75_Sum_of_Array_Elements;

public class SumOfArrayElements {
    public int arraySum(int[] nums) {      
        return sum(nums,0);
    }
    public int sum(int[] nums,int i){
        if(i==nums.length-1){
            return nums[i];
        }
        return nums[i]+sum(nums,i+1);
    }
}
