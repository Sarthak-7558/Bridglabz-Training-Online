package Day26Dec2026;

public class Equilibrium {
    public static void main(String[] args) {
        int[] a = {1, 7, 3, 6, 5, 6};

        int total = 0;
        int left = 0;
        int found = 0;

        for (int i = 0; i < a.length; i++) {
            total += a[i];
        }

        for (int i = 0; i < a.length; i++) {
            int right = total - left - a[i];

            if (left == right) {
                System.out.println("Balance Point: Slot " + (i + 1) + " (Weight: " + a[i] + ")");
                found = 1;
                break;
            }
            left += a[i];
        }

        if (found == 0) {
            System.out.println("No Balance Point");
        }
    }
}
