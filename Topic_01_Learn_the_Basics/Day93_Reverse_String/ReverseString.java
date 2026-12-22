package Topic_01_Learn_the_Basics.Day93_Reverse_String;

import java.util.List;

public class ReverseString {
    public void reverseString(List<Character> s) {
        int j=s.size()-1;
        for(int i=0;i<s.size()/2;i++){
            char ch=s.get(i);
            s.set(i,s.get(j));
            s.set(j,ch);
            j--;
        }
    }
}
