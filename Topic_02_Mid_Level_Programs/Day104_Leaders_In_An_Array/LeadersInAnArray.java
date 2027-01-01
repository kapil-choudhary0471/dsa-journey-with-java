package Topic_02_Mid_Level_Programs.Day104_Leaders_In_An_Array;

import java.util.ArrayList;
import java.util.List;

public class LeadersInAnArray {
    public List<Integer> leaders(int[] nums) {
        List<Integer> listOfLeaders=new ArrayList<>();
        int max=Integer.MIN_VALUE;
        for(int i=nums.length-1;i>=0;i--){
            if(nums[i]>max){
                listOfLeaders.add(nums[i]);
                max=nums[i];
            }
        }
        int i=0;
        int j=listOfLeaders.size()-1;
        while(i<j){
            Integer temp=listOfLeaders.get(i);
            listOfLeaders.set(i,listOfLeaders.get(j));
            listOfLeaders.set(j,temp);
            i++;
            j--;
        }
        
        return listOfLeaders; 
        
        /*
        for(int i=0;i<nums.length;i++){
            boolean isLeader=true;
            for(int j=i+1;j<nums.length;j++){
                if(nums[i]<=nums[j]){
                    isLeader=false;
                    break;
                }
            }
            if(isLeader){
                listOfLeaders.add(nums[i]);
            }
        }
        return listOfLeaders;
        */
    }
}
