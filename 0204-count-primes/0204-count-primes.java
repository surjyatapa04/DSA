class Solution {
    public int countPrimes(int n) {
        boolean[] crossedOut = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (!crossedOut[i]) {
                count++;
                for (int j = i * 2; j < n; j += i) {
                    crossedOut[j] = true;
                }
            }
        }

        return count;
    }
}
