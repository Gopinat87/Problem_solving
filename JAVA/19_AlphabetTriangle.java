class AlphabetTriangle {
    public static void main(String[] args) {
        int n = 5;

        // Program 1: Increasing alphabets
        // Use character codes to convert a number into a letter.
        System.out.println("\nProgram 1: Increasing alphabets");
        {
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print((char)(65 + j) + " ");
                }
                System.out.println();
            }
        }

        // Program 2: Repeated alphabets
        // Use character codes to convert a number into a letter.
        System.out.println("\nProgram 2: Repeated alphabets");
        {
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print((char)(65 + i-1) + " ");
                }
                System.out.println();
            }
        }

        // Program 3: Reverse alphabets
        // Use character codes to convert a number into a letter.
        System.out.println("\nProgram 3: Reverse alphabets");
        {
            for (int i = 1; i <= n; i++) {
                for (int j = 0; j < i; j++) {
                    System.out.print((char)(65 + i-j-1) + " ");
                }
                System.out.println();
            }
        }
    }
}
