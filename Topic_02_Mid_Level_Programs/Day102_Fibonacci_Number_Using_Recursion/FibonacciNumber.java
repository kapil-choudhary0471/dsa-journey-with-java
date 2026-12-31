package Topic_02_Mid_Level_Programs.Day102_Fibonacci_Number_Using_Recursion;

public class FibonacciNumber {
    public int fib(int n) {
        if(n==0){
            return 0;
        }
        if(n==1){
            return 1;
        }
        return fib(n-1)+fib(n-2);
    }
}
