package Day22Dec2026;

public class UniversityScore {

    public static void main(String[] args) {
        int s1 = 92;
        int s2 = 88;
        int s3 = 90;

        int total = s1 + s2 + s3;
        double percentage = (total / 300.0) * 100;
        double score = percentage / 10.0;
        String standing;

        if (s1 < 40 || s2 < 40 || s3 < 40) {
            standing = "Fail";
        }
        else if (score >= 8.5 && s1 >= 50 && s2 >= 50 && s3 >= 50) {
            standing = "First Division with Distinction";
        }
        else if (score >= 6.0) {
            standing = "First Division";
        }
        else if (score >= 4.0) {
            standing = "Pass";
        }
        else {
            standing = "Fail";
        }

        System.out.printf("Percentage: %.2f%% | Score: %.2f/10 | Standing: %s",
                percentage, score, standing);
    }
}