package Topic_01_Learn_the_Basics.Day89_Roman_To_Integer;

public class RomanToInteger {
    public int romanToInt(String s) {
        int sum=0; 
        String roman="IVXLCDM";
    
        for(int i=0;i<s.length();i++){

            switch(s.charAt(i)){
                case 'I'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>0)
                        sum-=1;
                    else
                        sum+=1;
                }
                case 'V'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>1)
                        sum-=5;
                    else 
                        sum+=5;
                }
                case 'X'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>2)
                        sum-=10;
                    else 
                        sum+=10;
                }
                case 'L'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>3)
                        sum-=50;
                    else 
                        sum+=50;
                }
                case 'C'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>4)
                        sum-=100;
                    else 
                        sum+=100;
                }
                case 'D'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>5)
                        sum-=500;
                    else 
                        sum+=500;
                }
                case 'M'->{
                	if(i!=s.length()-1&&roman.indexOf(s.charAt(i+1))>6)
                        sum-=1000;
                    else 
                        sum+=1000;
                }
            }
        }
        return sum; 
    }
}
