package Day26Dec2026;

public class GridMultiplication {
    public static void main(String[] args) {
        int[][] a = {
                {1, 2},
                {3, 4}
        };

        int[][] b = {
                {5, 6},
                {7, 8}
        };

        int r1 = a.length;
        int c1 = a[0].length;
        int c2 = b[0].length;

        int[][] result = new int[r1][c2];

        if (c1 != b.length) {
            System.out.println("Multiplication not possible");
        } else {

            for (int i = 0; i < r1; i++) {
                for (int j = 0; j < c2; j++) {

                    for (int k = 0; k < c1; k++) {
                        result[i][j] += a[i][k] * b[k][j];
                    }
                }
            }

            System.out.println("Product Grid:");

            for (int i = 0; i < r1; i++) {
                System.out.print("[");

                for (int j = 0; j < c2; j++) {
                    System.out.print(result[i][j]);

                    if (j < c2 - 1) {
                        System.out.print(", ");
                    }
                }

                System.out.println("]");
            }
        }
    }
}