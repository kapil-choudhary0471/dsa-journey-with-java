package Topic_01_Learn_the_Basics.Day94_Longest_Common_Prefix;

public class LongestCommonPrefix {
    public String longestCommonPrefix(String[] str) {
        int minLen=Integer.MAX_VALUE;
        for(int i=0;i<str.length;i++){
            if(str[i].length()<minLen){
                minLen=str[i].length();
            }
        }
        int indexOfLCP=-1;
        for(int i=0;i<minLen;i++){
            boolean isEqual=true;
            for(int j=1;j<str.length;j++){
                if(str[0].charAt(i)!=str[j].charAt(i)){
                    isEqual=false;
                    break;
                }
            }
            if(isEqual){
                indexOfLCP=i;
            }else{
                break;
            }
        }
        if(indexOfLCP==-1){
            return "";
        }
        return str[0].substring(0,indexOfLCP+1);
    }
}
