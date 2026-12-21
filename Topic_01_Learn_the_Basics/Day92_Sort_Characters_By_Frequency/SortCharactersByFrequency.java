package Topic_01_Learn_the_Basics.Day92_Sort_Characters_By_Frequency;

import java.util.ArrayList;
import java.util.List;

public class SortCharactersByFrequency {
    public List<Character> frequencySort(String s) {
        List<Character> list=new ArrayList<>();
        int countChar[]=new int[26];
        
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            countChar[ch-'a']++;
            if(countChar[ch-'a']==1){
                list.add(ch);
            }
        }
        list.sort((c1,c2)->countChar[c2-97]==countChar[c1-97]?c1-c2:countChar[c2-97]-countChar[c1-97]);
        
        return list;
    }
}
