package Topic_02_Mid_Level_Programs.Day101_Add_Digits_Using_Recursion;

public class AddDigits {
    public int addDigits(int num) {
        if(num/10==0){
            return num;
        }
        return add(num,0);
    }
    public int add(int num, int sum){
        if(sum/10==0&&sum!=0&&num==0){
            return sum;
        }
        if(num==0){
            num=sum;
            sum=0;
        }
        int digit=num%10;
        sum=sum+digit;
        num=num/10;
        return add(num,sum);
    }
}
