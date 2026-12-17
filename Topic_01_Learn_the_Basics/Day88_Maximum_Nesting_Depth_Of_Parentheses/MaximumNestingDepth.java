package Topic_01_Learn_the_Basics.Day88_Maximum_Nesting_Depth_Of_Parentheses;

public class MaximumNestingDepth {
    public int maxDepth(String s) {
        int count=0;
        int countMax=0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('){
                count++;
                if(countMax<count){
                    countMax=count;
                }
            }else if(s.charAt(i)==')'){
                count--;
            }
        }
        return countMax;
    }
}
