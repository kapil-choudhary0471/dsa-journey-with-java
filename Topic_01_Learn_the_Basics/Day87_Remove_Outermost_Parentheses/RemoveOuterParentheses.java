package Topic_01_Learn_the_Basics.Day87_Remove_Outermost_Parentheses;

public class RemoveOuterParentheses {
    public String removeOuterParentheses(String s) {
        int count=0;
        StringBuilder result=new StringBuilder();
        for(int i=0;i<s.length();i++){
            if(s.charAt(i)=='('&&count==0){
                count++;
            }else if(s.charAt(i)==')'&&count==1){
                count--;
            }else if(s.charAt(i)=='('){
                result.append("(");
                count++;
            }else if(s.charAt(i)==')'){
                result.append(")");
                count--;
            }
        }
        return new String(result);
    }
}
