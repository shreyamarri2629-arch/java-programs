import java.util.Scanner;

class DistinctElement {
    public static void main (String[] args) {

        Scanner sc = new Scanner(System.in);
        int n, i;
        int lar, secLar;

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter array elements:");
        for (i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        // Find the largest element
        lar = a[0];
        for (i = 1; i < n; i++) {
            if (a[i] > lar) {
                lar = a[i];
            }       }
        // Find the largest element smaller than largest
        secLar = a[0];
        for (i = 0; i < n; i++) {
            if (a[i] < lar) {
                secLar = a[i];
                break;
            }  }
        for (i = 0; i < n; i++) {
            if (a[i] < lar && a[i] > secLar) {
                secLar = a[i];
            }  }
         System.out.println("Largest element = " + lar);
         System.out.println("Second largest distinct element = " + secLar);
    }  }
