import java.util.Scanner;

class SaddlePoint {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int rows, cols;

        System.out.print("Enter number of rows: ");
        rows = sc.nextInt();
        System.out.print("Enter number of columns: ");
        cols = sc.nextInt();

        int[][] a = new int[rows][cols];

        System.out.println("Enter array elements:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                a[i][j] = sc.nextInt();
            } }
        boolean found = false;
        for (int i = 0; i < rows; i++) {
            // Find the smallest element in the current row
            int smallest = a[i][0];
            int col = 0;

            for (int j = 1; j < cols; j++) {
                if (a[i][j] < smallest) {
                    smallest = a[i][j];
                    col = j;
                }  }

            // Check whether it is the largest element in its column
            boolean larCol = true;
            for (int k = 0; k < rows; k++) {
                if (a[k][col] > smallest) {
                    larCol = false;
                    break;
                }  }

            if (larCol) {
                System.out.println("Saddle Point = " + smallest);
                found = true;
            }  }
        if (found == false) {
            System.out.println("No Saddle Point found.");
        }     }   }



