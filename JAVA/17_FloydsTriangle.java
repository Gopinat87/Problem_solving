class FloydsTriangle {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Increasing numbers
        // Keep a counter across rows and increase it after each number.
        System.out.println("\nProgram 1: Increasing numbers");
        {
            int num = 1;
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print(num + " ");
                    num += 1;
                }
                System.out.println();
            }
        }

        // Program 2: Reverse row order
        // Keep a counter across rows and increase it after each number.
        System.out.println("\nProgram 2: Reverse row order");
        {
            int num = 1;
            for (int i = n; i >= 1; i--) {
                for (int j = 0; j < i; j++) {
                    System.out.print(num + " ");
                    num += 1;
                }
                System.out.println();
            }
        }

        // Program 3: Even numbers
        // Keep a counter across rows and increase it after each number.
        System.out.println("\nProgram 3: Even numbers");
        {
            int num = 2;
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print(num + " ");
                    num += 2;
                }
                System.out.println();
            }
        }
    }
}
