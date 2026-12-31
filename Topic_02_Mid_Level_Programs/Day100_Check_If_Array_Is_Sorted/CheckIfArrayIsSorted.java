package Topic_02_Mid_Level_Programs.Day100_Check_If_Array_Is_Sorted;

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
