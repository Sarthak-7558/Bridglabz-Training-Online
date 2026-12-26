package Day21Dec2026;

class EggCarton {
    public static void main(String args[]) {

        int totalEggs = 149;

        int fullTrays = totalEggs / 12;

        int leftoverEggs = totalEggs % 12;

        System.out.println("Total Eggs Collected: " + totalEggs);
        System.out.println("Complete Trays: " + fullTrays);
        System.out.println("Leftover Eggs: " + leftoverEggs);
    }
}
