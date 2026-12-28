class PascalsTriangle {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Standard triangle
        // Calculate binomial coefficients for each row.
        System.out.println("\nProgram 1: Standard triangle");
        {
            for (int i = 0; i < n; i++) {
                int value = 1;
                for (int j = 0; j <= i; j++) {
                    System.out.print(value + " ");
                    value = value * (i-j) / (j+1);
                }
                System.out.println();
            }
        }

        // Program 2: Centered triangle
        // Calculate binomial coefficients for each row.
        System.out.println("\nProgram 2: Centered triangle");
        {
            for (int i = 0; i < n; i++) {
                System.out.print(" ".repeat(n-i-1));
                int value = 1;
                for (int j = 0; j <= i; j++) {
                    System.out.print(value + " ");
                    value = value * (i-j) / (j+1);
                }
                System.out.println();
            }
        }

        // Program 3: Factorial method
        // Calculate binomial coefficients for each row.
        System.out.println("\nProgram 3: Factorial method");
        {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j <= i; j++) {
                    System.out.print(factorial(i) / (factorial(j)*factorial(i-j)) + " ");
                }
                System.out.println();
            }
        }
    }
    static long factorial(int x) {
        long result = 1;
        for (int i = 2; i <= x; i++) result *= i;
        return result;
    }
}
