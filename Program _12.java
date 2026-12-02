import java.util.Scanner;

public class MatrixAddition {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of matrices: ");
        int n = sc.nextInt();

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter number of columns: ");
        int cols = sc.nextInt();

        int[][] sum = new int[rows][cols];

        for (int k = 1; k <= n; k++) {
            System.out.println("Enter elements of Matrix " + k);

            for (int i = 0; i < rows; i++) {
                for (int j = 0; j < cols; j++) {
                    sum[i][j] = sum[i][j] + sc.nextInt();
                }
            }
        }

        System.out.println("Sum of Matrices:");

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(sum[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}

/*
OUTPUT:
Enter number of matrices: 2
Enter number of rows: 2
Enter number of columns: 2
Enter elements of Matrix 1
1 2
3 4
Enter elements of Matrix 2
5 6
7 8
Sum of Matrices:
6 8
10 12
*/
