package Day24Dec2026;

public class QuadraticNature {

    public static void main(String[] args) {

        float a = 1;
        float b = -5;
        float c = 6;

        float D = b*b - 4*a*c;

        System.out.println("Discriminant: " + D);

        if(D > 0) {

            double root1 = (-b + Math.sqrt(D)) / (2*a);
            double root2 = (-b - Math.sqrt(D)) / (2*a);

            System.out.println("Two Real Roots");
            System.out.println("Root 1: " + root1);
            System.out.println("Root 2: " + root2);

        } else if(D == 0) {

            double root = -b / (2*a);

            System.out.println("Day26Dec2026.Repeated One Real Root");
            System.out.println("Root: " + root);

        } else {

            System.out.println("No Real Roots");

        }
    }
}
