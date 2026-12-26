package Day26Dec2026;

public class Repeated {
    public static void main(String[] args) {
        int[] a = {4, 7, 2, 7, 9, 2, 5};

        int found = 0;

        for (int i = 0; i < a.length; i++) {

            for (int j = 0; j < i; j++) {

                if (a[i] == a[j]) {
                    System.out.println("First Repeat Found: " + a[i] +
                            " (at Position " + (i + 1) + ")");
                    found = 1;
                    break;
                }
            }

            if (found == 1) {
                break;
            }
        }

        if (found == 0) {
            System.out.println("No Repeating Element");
        }
    }
}