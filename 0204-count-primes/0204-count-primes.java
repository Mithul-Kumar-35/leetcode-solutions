class Solution {
    public int countPrimes(int n) {
        if (n <= 2) return 0;
        boolean[] np = new boolean[n];
        int count = 0;

        for (int i = 2; i < n; i++) {
            if (!np[i]) {
                count++;
                if ((long) i*i < n) {
                    for (int j = i*i; j < n; j += i) {
                        np[j] = true;
                    }
                }
            }
        }
        return count;
    }
}