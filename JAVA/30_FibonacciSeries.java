class FibonacciSeries {
    public static void main(String[] args) {
        int n = 10;
        // Add the previous two numbers using a for loop.
        int a = 0, b = 1;
        for (int i = 0; i < n; i++) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
        }
        System.out.println();

        // Generate the series using a while loop.
        a = 0; b = 1;
        int i = 0;
        while (i < n) {
            System.out.print(a + " ");
            int next = a + b;
            a = b;
            b = next;
            i++;
        }
        System.out.println();

        // Calculate each term using recursion.
        for (i = 0; i < n; i++) System.out.print(fib(i) + " ");
        System.out.println();
    }
    // Return the sum of the previous two terms.
    static int fib(int n) {
        if (n <= 1) return n;
        return fib(n - 1) + fib(n - 2);
    }
}
