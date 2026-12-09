package Topic_01_Learn_the_Basics.Day80_Pow_X_N;

public class PowXN {
    public double myPow(double x, int n) {
        long power = n;

        if (power < 0) {
            x = 1 / x;
            power = -power;
        }

        return powerHelper(x, power);
    }

    public double powerHelper(double x, long n) {
        if (n == 0) {
            return 1.0;
        }

        double half = powerHelper(x, n / 2);

        if (n % 2 == 0) {
            return half * half;
        }

        return half * half * x;
    }
}
