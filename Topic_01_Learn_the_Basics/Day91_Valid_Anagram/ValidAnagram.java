package Topic_01_Learn_the_Basics.Day91_Valid_Anagram;

public class ValidAnagram {
    public boolean anagramStrings(String s, String t) {
        if(s.length()!=t.length()){
            return false;
        }
        int freqChar[]=new int[26];
        for(int i=0;i<s.length();i++){
            freqChar[s.charAt(i)-'a']++;
            freqChar[t.charAt(i)-'a']--;
        }
        for(int freqCount:freqChar){
            if(freqCount!=0){
                return false;
            }
        }
        return true;
        
        /*char[] str1=s.toCharArray();
        Arrays.sort(str1);
        s=String.valueOf(str1);

        str1=t.toCharArray();
        Arrays.sort(str1);
        t=String.valueOf(str1);

        return s.equals(t);*/
    }
}
