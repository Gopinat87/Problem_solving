class BinaryTriangle {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Alternating by position
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 1: Alternating by position");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<i+1; j++) {
                System.out.print((true ? Integer.toString((i+j+1)%2) : " ") + " ");
            }
            System.out.println();
        }

        // Program 2: Alternating by column
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 2: Alternating by column");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<i+1; j++) {
                System.out.print((true ? Integer.toString((j+1)%2) : " ") + " ");
            }
            System.out.println();
        }

        // Program 3: Alternating by row
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 3: Alternating by row");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<i+1; j++) {
                System.out.print((true ? Integer.toString((i+1)%2) : " ") + " ");
            }
            System.out.println();
        }
    }
}
