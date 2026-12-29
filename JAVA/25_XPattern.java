class XPattern {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Star pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 1: Star pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((j==i || j==2*n-2-i ? "*" : " ") + " ");
            }
            System.out.println();
        }

        // Program 2: Row number pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 2: Row number pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((j==i || j==2*n-2-i ? Integer.toString(i+1) : " ") + " ");
            }
            System.out.println();
        }

        // Program 3: Alphabet pattern
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 3: Alphabet pattern");
        for (int i=0; i<2*n-1; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((j==i || j==2*n-2-i ? Character.toString((char)(65+i)) : " ") + " ");
            }
            System.out.println();
        }
    }
}
