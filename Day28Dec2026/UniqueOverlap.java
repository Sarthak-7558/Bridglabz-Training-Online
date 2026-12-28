package Day28Dec2026;
import java.util.Arrays;

public class UniqueOverlap {
    public static void main(String[] args) {
        int[] a = {10, 20, 20, 30, 50};
        int[] b = {20, 30, 30, 40, 50};
        int[] result = new int[Math.min(a.length, b.length)];

        int i = 0;
        int j = 0;
        int k = 0;

        while (i < a.length && j < b.length) {
            if (a[i] == b[j]) {
                if (k == 0 || result[k - 1] != a[i]) {
                    result[k] = a[i];
                    k++;
                }
                i++;
                j++;
            } else if (a[i] < b[j]) {
                i++;
            } else {
                j++;
            }
        }

        System.out.println("Unique Shared Codes: " + Arrays.toString(Arrays.copyOf(result, k)));
    }
}
