class HollowSquare {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Star hollow square
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 1: Star hollow square");
        {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print((i==0 || i==n-1 || j==0 || j==n-1 ? "*" : " ") + " ");
                }
                System.out.println();
            }
        }

        // Program 2: Number hollow square
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 2: Number hollow square");
        {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print((i==0 || i==n-1 || j==0 || j==n-1 ? String.valueOf(i+1) : " ") + " ");
                }
                System.out.println();
            }
        }

        // Program 3: Alphabet hollow square
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 3: Alphabet hollow square");
        {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    System.out.print((i==0 || i==n-1 || j==0 || j==n-1 ? String.valueOf((char)(65+i)) : " ") + " ");
                }
                System.out.println();
            }
        }
    }
}
