package Topic_01_Learn_the_Basics.Day100_Check_If_Array_Is_Sorted;

import java.util.ArrayList;

public class CheckIfArrayIsSorted {
    public boolean isSorted(ArrayList<Integer> nums) {
        for(int i=0;i<nums.size()-1;i++){
            if(nums.get(i)>nums.get(i+1)){
                return false;
            }
        }
        return true;
    }
}
