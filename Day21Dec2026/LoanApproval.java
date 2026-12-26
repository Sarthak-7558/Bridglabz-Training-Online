package Day21Dec2026;

public class LoanApproval {

    public void checkLoan(int score, double income, double debt) {

        String decision = "";
        if (score < 600) {
            decision = "Rejected";
        } else if (score >= 750 && debt <= 40) {
            decision = "Approved (Prime 9.0%)";
        } else if (score >= 600 && score <= 749 &&
            debt <= 35 && income >= 400000) {
            decision = "Approved (Standard 11.5%)";
        } else {
            decision = "Manual Review";
        }
        System.out.println("Loan Decision: " + decision);
    }

    public static void main(String args[]) {
        LoanApproval obj = new LoanApproval();
        obj.checkLoan(780, 900000, 32);
    }
}
