class EvenOdd {
    public static void main(String[] args) {
        // Program 1: Check whether a number is even or odd using modulus.
        int num = 12;
        if (num % 2 == 0) {
            System.out.println("Even");
        } else {
            System.out.println("Odd");
        }
        // Program 2: Print even numbers from 1 to 20.
        for (int i = 1; i <= 20; i++) {
            if (i % 2 == 0) System.out.print(i + " ");
        }
        System.out.println();
        // Program 3: Count even and odd numbers in an array.
        int even = 0, odd = 0;
        int[] numbers = {2, 5, 8, 11, 14};
        for (int value : numbers) {
            if (value % 2 == 0) even++;
            else odd++;
        }
        System.out.println("Even count: " + even);
        System.out.println("Odd count: " + odd);
    }
}
