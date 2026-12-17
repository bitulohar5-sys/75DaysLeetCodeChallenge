class Solution {
    public boolean isAdditiveNumber(String num) {
        int n = num.length();

        for (int i = 1; i <= n / 2; i++) {

            // First number cannot have leading zero
            if (num.charAt(0) == '0' && i > 1)
                break;

            for (int j = 1; Math.max(i, j) <= n - i - j; j++) {

                // Second number cannot have leading zero
                if (num.charAt(i) == '0' && j > 1)
                    break;

                String a = num.substring(0, i);
                String b = num.substring(i, i + j);

                if (check(num, i + j, a, b))
                    return true;
            }
        }

        return false;
    }

    private boolean check(String num, int start,
                          String a, String b) {

        if (start == num.length())
            return true;

        String sum = add(a, b);

        if (!num.startsWith(sum, start))
            return false;

        return check(num, start + sum.length(), b, sum);
    }

    // Add two numbers as strings
    private String add(String a, String b) {

        StringBuilder sb = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        while (i >= 0 || j >= 0 || carry > 0) {

            int sum = carry;

            if (i >= 0)
                sum += a.charAt(i--) - '0';

            if (j >= 0)
                sum += b.charAt(j--) - '0';

            sb.append(sum % 10);
            carry = sum / 10;
        }

        return sb.reverse().toString();
    }
}
