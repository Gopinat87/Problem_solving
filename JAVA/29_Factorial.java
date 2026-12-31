class Factorial {
    public static void main(String[] args) {
        int n = 5;
        // Multiply integers from 1 to n using a for loop.
        long result = 1;
        for (int i = 1; i <= n; i++) result *= i;
        System.out.println(result);

        // Repeat multiplication using a while loop.
        result = 1;
        int i = 1;
        while (i <= n) {
            result *= i;
            i++;
        }
        System.out.println(result);

        // Call the recursive method.
        System.out.println(factorial(n));
    }
    // Recursion stops at 0 or 1.
    static long factorial(int n) {
        if (n <= 1) return 1;
        return n * factorial(n - 1);
    }
}
