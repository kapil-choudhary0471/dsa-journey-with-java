package Topic_01_Learn_the_Basics.Day96_Reverse_String_Using_Recursion;

import java.util.ArrayList;

public class ReverseString {
    public ArrayList<Character> reverseString(ArrayList<Character> s) {
        int index1=0;
        int index2=s.size()-1;
        return swap(s,index1,index2);
    }
    public ArrayList<Character> swap(ArrayList<Character> s, int index1, int index2){
        if(index1>=index2){
            return s;
        }
        Character tempChar=s.get(index1);
        s.set(index1,s.get(index2));
        s.set(index2,tempChar);

        return swap(s,++index1,--index2);
    }
}
