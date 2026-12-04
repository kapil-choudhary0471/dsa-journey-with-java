package Topic_01_Learn_the_Basics.Day74_Factorial_Using_Recursion;

class Factorial {
    public long factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }

        return n * factorial(n - 1);
    }
}