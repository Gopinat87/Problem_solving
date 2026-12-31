class PrimeNumber {
    public static void main(String[] args) {
        // Check a single number.
        System.out.println(isPrime(17));

        // Print all prime numbers from 1 to 50.
        for (int n = 1; n <= 50; n++) {
            if (isPrime(n)) System.out.print(n + " ");
        }
        System.out.println();

        // Count prime numbers in the range.
        int count = 0;
        for (int n = 1; n <= 50; n++) {
            if (isPrime(n)) count++;
        }
        System.out.println(count);
    }
    // Check divisors up to the square root of n.
    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int i = 2; i <= n / i; i++) {
            if (n % i == 0) return false;
        }
        return true;
    }
}
