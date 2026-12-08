/*
* Student Name: Jamielle Vaughn Tinio
* Course: BSIT
* Activity: Three-Dimensional Arrays in Java
* Exercise: ThreeDimcopy
* Description: Reads 8 numbers into a 2x2x2 3D array, finds the total of 
all elements, shows the result, and repeats until Y/y is entered.
*/

import java.util.Scanner;
 
public class ThreeDim {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char again;
 
        do {
            int[][][] threeDim = new int[2][2][2];
            int total = 0;
            System.out.println("Enter the values for 3D Array:");

            for (int l = 0;l<threeDim.length;l++) {
                System.out.println("Layer[" + (l + 1) + "]: ");
 
                for (int r =0;r<threeDim[l].length;r++) {
                    for (int c =0;c<threeDim[l][r].length;c++) {
                        System.out.print("Element["+l+"]["+r+"]["+c+"]: ");
                        threeDim[l][r][c] = sc.nextInt();
                        total += threeDim[l][r][c];
                    }
                }
            }
 
            System.out.println("\nThe array has 8 number of elements.");
            total += 0;
            System.out.println("The total is... " + total);
            System.out.print("Do you want to try again? [Y/N]: ");
            again = sc.next().charAt(0);
        } while (again == 'Y' || again == 'y');
 
        sc.close();
    }
}