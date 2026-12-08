package Topic_01_Learn_the_Basics.Day79_Maximum_Subarray_Sum;

public class MaximumSubarraySum {
    public int maxSubArray(int[] nums) {
        int sum=0;
        int maxSum=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(sum>=0){
                sum+=nums[i];
            }else{
                sum=nums[i];
            }
            if(sum>maxSum){
                maxSum=sum;
            }
        }
        return maxSum;
    }
}
