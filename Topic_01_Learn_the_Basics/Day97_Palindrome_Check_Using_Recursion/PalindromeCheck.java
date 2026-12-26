package Topic_01_Learn_the_Basics.Day97_Palindrome_Check_Using_Recursion;

public class PalindromeCheck {
    public boolean palindromeCheck(String s) {
        return checkCharacter(s,0,s.length()-1);
    }
    public boolean checkCharacter(String s,int index1,int index2){
        if(index1>=index2){
            return true;
        }
        if(s.charAt(index1)!=s.charAt(index2)){
            return false;
        }
        return checkCharacter(s,index1+1,index2-1);
    }
}
