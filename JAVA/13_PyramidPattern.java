// Pattern practice: three programs in one file.
class PyramidPattern {
    public static void main(String[] args) {
        int n = 5; // Number of rows

        // Program 1: Solid pyramid
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 1: Solid pyramid");
        for (int i = 1; i <= n; i++) {
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next row.
        }
        System.out.println();

        // Program 2: Spaced-star pyramid
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 2: Spaced-star pyramid");
        for (int i = 1; i <= n; i++) {
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println(); // Move to the next row.
        }
        System.out.println();

        // Program 3: Hollow pyramid
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 3: Hollow pyramid");
        for (int i = 1; i <= n; i++) {
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                // Print stars only on the boundary.
                if (i == n || j == 1 || j == 2 * i - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println(); // Move to the next row.
        }
        System.out.println();

    }
}

/* Sample output (n = 5):
Program 1: Solid pyramid
    *
   ***
  *****
 *******
*********

Program 2: Spaced-star pyramid
    * 
   * * 
  * * * 
 * * * * 
* * * * * 

Program 3: Hollow pyramid
    *
   * *
  *   *
 *     *
*********

*/
