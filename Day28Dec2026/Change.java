package Day28Dec2026;

public class Change {
    public static void main(String[] args) {
        int paid = 2000;
        int ticketFare = 637;
        int changeOwed = paid - ticketFare;

        int[] denominations = {500, 200, 100, 50, 20, 10, 5, 2, 1};
        System.out.println("Change Owed: Rs " + changeOwed);

        for (int i = 0; i < denominations.length; i++) {
            int count = changeOwed / denominations[i];

            if (count > 0) {
                System.out.print(denominations[i] + "x" + count + " | ");
            }

            changeOwed = changeOwed % denominations[i];
        }
    }
}
