class Solution {
    public int largestPalindrome(int n) {

        if (n == 1) {
            return 9;
        }

        long max = (long) Math.pow(10, n) - 1;

        for (long left = max; left > max / 10; left--) {

            // Construct palindrome
            long palindrome = left;
            long temp = left;

            while (temp > 0) {
                palindrome = palindrome * 10 + temp % 10;
                temp /= 10;
            }

            // Check whether palindrome has two n-digit factors
            for (long i = max; i * i >= palindrome; i--) {

                if (palindrome % i == 0) {
                    return (int) (palindrome % 1337);
                }
            }
        }

        return 0;
    }
}
