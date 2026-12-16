class Solution {
    public int countPrimes(int n) {
        if (n <= 2) {
            return 0;
        }
        int count = 1;
        n = n - 1;
        if (n % 2 == 0) {
            n--;
        }
        while (n > 2) {
            boolean isPrime = true;
            for (int i = 3; i * i <= n; i += 2) {
                if (n % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                count++;
            }
            n -= 2;
        }
        return count;
    }
}
