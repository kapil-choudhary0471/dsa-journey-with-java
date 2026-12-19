package Topic_01_Learn_the_Basics.Day90_String_To_Integer_ATOI;

public class StringToInteger {
    public int myAtoi(String input) {
        input = input.trim();

        if (input.length() == 0) {
            return 0;
        }

        long num = 0;
        boolean isNegative = false;
        boolean isNumStart = false;

        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (ch >= '0' && ch <= '9') {
                isNumStart = true;
                num = num * 10 + (ch - '0');

                if (isNegative && num > 2147483648L) {
                    return Integer.MIN_VALUE;
                }

                if (!isNegative && num > Integer.MAX_VALUE) {
                    return Integer.MAX_VALUE;
                }
            }
            else if ((ch == '-' || ch == '+') && !isNumStart && num == 0) {
                if (i != 0) {
                    break;
                }
                isNegative = (ch == '-');
            }
            else {
                break;
            }
        }

        return isNegative ? (int)-num : (int)num;
    }
}
