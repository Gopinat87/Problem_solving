class NumberTriangle {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Increasing numbers
        // Count from 1 to the row number.
        System.out.println("\nProgram 1: Increasing numbers");
        for (int i=1; i<=n; i++) {
            for (int c=1; c<=i; c++) {
                System.out.print((c) + " ");
            }
            System.out.println();
        }

        // Program 2: Repeated row number
        // Repeat the row number in each column.
        System.out.println("\nProgram 2: Repeated row number");
        for (int i=1; i<=n; i++) {
            for (int c=1; c<=i; c++) {
                System.out.print((i) + " ");
            }
            System.out.println();
        }

        // Program 3: Descending numbers
        // Count down to 1.
        System.out.println("\nProgram 3: Descending numbers");
        for (int i=1; i<=n; i++) {
            for (int c=1; c<=i; c++) {
                System.out.print((i-c+1) + " ");
            }
            System.out.println();
        }
    }
}
