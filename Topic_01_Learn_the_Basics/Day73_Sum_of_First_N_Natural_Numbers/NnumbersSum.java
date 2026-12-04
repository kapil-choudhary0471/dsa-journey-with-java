package Topic_01_Learn_the_Basics.Day73_Sum_of_First_N_Natural_Numbers;

class Solution {
    public int NnumbersSum(int N) {
        if (N == 0) {
            return 0;
        }

        return N + NnumbersSum(N - 1);
    }
}