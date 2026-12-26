package Day26Dec2026;

public class TwoLineSeating {
    public static void main(String[] args) {
        int[][] a = {
                {8, 1, 6},
                {3, 5, 7},
                {4, 9, 2}  };

        int sum = a[0][0] + a[0][1] + a[0][2];
        int valid = 1;

        for (int i = 0; i < 3; i++) {
            int rowSum = 0;

            for (int j = 0; j < 3; j++) {
                rowSum += a[i][j];
            }

            if (rowSum != sum) {
                valid = 0;
                break;
            }
        }

        for (int j = 0; j < 3 && valid == 1; j++) {
            int colSum = 0;

            for (int i = 0; i < 3; i++) {
                colSum += a[i][j];
            }

            if (colSum != sum) {
                valid = 0;
                break;
            }
        }

        int d1 = a[0][0] + a[1][1] + a[2][2];
        int d2 = a[0][2] + a[1][1] + a[2][0];

        if (d1 != sum || d2 != sum) {
            valid = 0;
        }

        if (valid == 1) {
            System.out.println("Magic Square Check: Valid (Target Sum: " + sum + ")");
        } else {
            System.out.println("Not Magic");
        }
    }
}