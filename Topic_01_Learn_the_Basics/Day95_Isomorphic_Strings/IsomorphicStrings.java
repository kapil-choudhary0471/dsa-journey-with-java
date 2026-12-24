package Topic_01_Learn_the_Basics.Day95_Isomorphic_Strings;

public class IsomorphicStrings {
    public boolean isomorphicString(String s, String t) {
        int charDiff[]=new int[s.length()];
        for(int i=0;i<charDiff.length;i++){
            charDiff[i]=s.charAt(i)-t.charAt(i);
        } 
        for(int i=0;i<s.length();i++){
            for(int j=i+1;j<s.length();j++){
                if((s.charAt(i)==s.charAt(j))||(t.charAt(i)==t.charAt(j))){
                    if(charDiff[i]!=charDiff[j]){
                        return false; 
                    }
                }
            }
        }
        return true;
    }
}
