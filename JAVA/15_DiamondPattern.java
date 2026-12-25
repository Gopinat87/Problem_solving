class DiamondPattern {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Solid pattern
        // Print all stars in each row.
        System.out.println("\nProgram 1: Solid pattern");
        for (int row=1; row<2*n; row++) {
            int i = n-Math.abs(n-row);
            System.out.print(" ".repeat(n-i));
            System.out.println("*".repeat(2*i-1));
        }

        // Program 2: Spaced stars
        // Separate stars with spaces.
        System.out.println("\nProgram 2: Spaced stars");
        for (int row=1; row<2*n; row++) {
            int i = n-Math.abs(n-row);
            System.out.print(" ".repeat(n-i));
            System.out.println("* ".repeat(i));
        }

        // Program 3: Hollow pattern
        // Print only boundary stars.
        System.out.println("\nProgram 3: Hollow pattern");
        for (int row=1; row<2*n; row++) {
            int i = n-Math.abs(n-row);
            System.out.print(" ".repeat(n-i));
            for (int c=0; c<2*i-1; c++) {
                System.out.print(c==0 || c==2*i-2 ? "*" : " ");
            }
            System.out.println();
        }
    }
}
