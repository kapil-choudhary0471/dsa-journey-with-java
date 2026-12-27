package Topic_01_Learn_the_Basics.Day98_Check_Prime_Using_Recursion;

public class CheckPrime {
    public boolean checkPrime(int num) {
        if(num<2){
            return false;
        }
        return check(num,2);
    }
    public boolean check(int num,int index){        
        if(index*index>num){
            return true;
        }
        if(num%index==0){
            return false;
        }
        return check(num,++index);
    }
}
