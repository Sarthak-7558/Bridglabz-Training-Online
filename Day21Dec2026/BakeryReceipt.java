package Day21Dec2026;

public class BakeryReceipt {

    public void calculate(int loaves, int buns) {

        double breadTotal = loaves * 40.00;
        double bunTotal = buns * 15.00;
        double bagFee = 5.00;

        double total = breadTotal + bunTotal + bagFee;

        System.out.println("Bread Loaves :"+breadTotal);
        System.out.println("Butter Buns:"+bunTotal);
        System.out.println("Carry Bag Fee :"+bagFee);
        System.out.println("Total Payable :"+total);
    }

    public static void main(String args[]) {

        BakeryReceipt obj = new BakeryReceipt();
        obj.calculate(3, 4);
    }
}
