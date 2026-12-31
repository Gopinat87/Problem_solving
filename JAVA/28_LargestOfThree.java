class LargestOfThree {
    public static void main(String[] args) {
        int a = 10, b = 25, c = 15;
        // Compare all three numbers.
        if (a >= b && a >= c) System.out.println(a);
        else if (b >= c) System.out.println(b);
        else System.out.println(c);

        // Compare two numbers first using nested if.
        if (a >= b) {
            if (a >= c) System.out.println(a);
            else System.out.println(c);
        } else {
            if (b >= c) System.out.println(b);
            else System.out.println(c);
        }

        // Use Math.max to compare the numbers.
        System.out.println(Math.max(a, Math.max(b, c)));
    }

}
