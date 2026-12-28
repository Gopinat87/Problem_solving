class HollowPyramid {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Star hollow pyramid
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 1: Star hollow pyramid");
        {
            for (int i = 0; i < n; i++) {
                System.out.print(" ".repeat(n-i-1));
                for (int j = 0; j <= 2*i; j++) {
                    System.out.print(j==0 || j==2*i || i==n-1 ? "*" : " ");
                }
                System.out.println();
            }
        }

        // Program 2: Number hollow pyramid
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 2: Number hollow pyramid");
        {
            for (int i = 0; i < n; i++) {
                System.out.print(" ".repeat(n-i-1));
                for (int j = 0; j <= 2*i; j++) {
                    System.out.print(j==0 || j==2*i || i==n-1 ? String.valueOf(i+1) : " ");
                }
                System.out.println();
            }
        }

        // Program 3: Alphabet hollow pyramid
        // Print symbols only on the boundary; leave the interior empty.
        System.out.println("\nProgram 3: Alphabet hollow pyramid");
        {
            for (int i = 0; i < n; i++) {
                System.out.print(" ".repeat(n-i-1));
                for (int j = 0; j <= 2*i; j++) {
                    System.out.print(j==0 || j==2*i || i==n-1 ? String.valueOf((char)(65+i)) : " ");
                }
                System.out.println();
            }
        }
    }
}
