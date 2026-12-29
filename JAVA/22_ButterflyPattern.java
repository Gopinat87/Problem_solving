class ButterflyPattern {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Star pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 1: Star pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = n-Math.abs(n-1-i);
            for (int j=0; j<2*n; j++) {
                System.out.print((j<k || j>=2*n-k ? "*" : " ") + " ");
            }
            System.out.println();
        }

        // Program 2: Row number pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 2: Row number pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = n-Math.abs(n-1-i);
            for (int j=0; j<2*n; j++) {
                System.out.print((j<k || j>=2*n-k ? Integer.toString(i+1) : " ") + " ");
            }
            System.out.println();
        }

        // Program 3: Alphabet pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 3: Alphabet pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = n-Math.abs(n-1-i);
            for (int j=0; j<2*n; j++) {
                System.out.print((j<k || j>=2*n-k ? Character.toString((char)(65+i)) : " ") + " ");
            }
            System.out.println();
        }
    }
}
