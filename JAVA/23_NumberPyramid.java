class NumberPyramid {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Repeated row number
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 1: Repeated row number");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((Math.abs(j-(n-1))<=k ? Integer.toString(i+1) : " ") + " ");
            }
            System.out.println();
        }

        // Program 2: Ascending and descending numbers
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 2: Ascending and descending numbers");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((Math.abs(j-(n-1))<=k ? Integer.toString(k+1-Math.abs(j-(n-1))) : " ") + " ");
            }
            System.out.println();
        }

        // Program 3: Increasing distance from center
        // Outer loop controls rows; inner loop controls columns.
        System.out.println("\nProgram 3: Increasing distance from center");
        for (int i=0; i<n; i++) {
            int k = i;
            for (int j=0; j<2*n-1; j++) {
                System.out.print((Math.abs(j-(n-1))<=k ? Integer.toString(Math.abs(j-(n-1))+1) : " ") + " ");
            }
            System.out.println();
        }
    }
}
