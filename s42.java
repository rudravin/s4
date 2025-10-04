package slip;

import java.util.Scanner;

public class s42 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n1. Addition");
            System.out.println("2. Multiplication");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                int r, c;
                System.out.print("Enter rows and columns: ");
                r = sc.nextInt();
                c = sc.nextInt();
                int[][] a = new int[r][c];
                int[][] b = new int[r][c];
                System.out.println("Enter first matrix:");
                for (int i = 0; i < r; i++)
                    for (int j = 0; j < c; j++) a[i][j] = sc.nextInt();
                System.out.println("Enter second matrix:");
                for (int i = 0; i < r; i++)
                    for (int j = 0; j < c; j++) b[i][j] = sc.nextInt();

                System.out.println("Sum:");
                for (int i = 0; i < r; i++) {
                    for (int j = 0; j < c; j++)
                        System.out.print((a[i][j] + b[i][j]) + "\t");
                    System.out.println();
                }

            } else if (choice == 2) {
                int r1, c1, r2, c2;
                System.out.print("Enter rows and cols of first matrix: ");
                r1 = sc.nextInt();
                c1 = sc.nextInt();
                System.out.print("Enter rows and cols of second matrix: ");
                r2 = sc.nextInt();
                c2 = sc.nextInt();

                if (c1 != r2) {
                    System.out.println("Multiplication not possible!");
                    continue;
                }

                int[][] m1 = new int[r1][c1];
                int[][] m2 = new int[r2][c2];
                System.out.println("Enter first matrix:");
                for (int i = 0; i < r1; i++)
                    for (int j = 0; j < c1; j++) m1[i][j] = sc.nextInt();
                System.out.println("Enter second matrix:");
                for (int i = 0; i < r2; i++)
                    for (int j = 0; j < c2; j++) m2[i][j] = sc.nextInt();

                int[][] prod = new int[r1][c2];
                for (int i = 0; i < r1; i++)
                    for (int j = 0; j < c2; j++)
                        for (int k = 0; k < c1; k++)
                            prod[i][j] += m1[i][k] * m2[k][j];

                System.out.println("Product:");
                for (int i = 0; i < r1; i++) {
                    for (int j = 0; j < c2; j++)
                        System.out.print(prod[i][j] + "\t");
                    System.out.println();
                }

            } else if (choice == 3) {
                System.out.println("Exiting...");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
