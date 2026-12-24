// Pattern practice: three programs in one file.
class InvertedStarTriangle {
    public static void main(String[] args) {
        int n = 5; // Number of rows

        // Program 1: Left-aligned inverted triangle
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 1: Left-aligned inverted triangle");
        for (int i = n; i >= 1; i--) {
            for (int s = 0; s < 0; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next row.
        }
        System.out.println();

        // Program 2: Right-aligned inverted triangle
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 2: Right-aligned inverted triangle");
        for (int i = n; i >= 1; i--) {
            for (int s = 0; s < n - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println(); // Move to the next row.
        }
        System.out.println();

        // Program 3: Hollow inverted triangle
        // Outer loop controls rows; inner loops print spaces and stars.
        System.out.println("Program 3: Hollow inverted triangle");
        for (int i = n; i >= 1; i--) {
            for (int s = 0; s < 0; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                // Print stars only on the boundary.
                if (i == n || j == 1 || j == i) {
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
Program 1: Left-aligned inverted triangle
*****
****
***
**
*

Program 2: Right-aligned inverted triangle
*****
 ****
  ***
   **
    *

Program 3: Hollow inverted triangle
*****
*  *
* *
**
*

*/
