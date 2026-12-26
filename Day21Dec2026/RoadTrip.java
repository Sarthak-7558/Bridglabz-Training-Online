package Day21Dec2026;

class RoadTrip {
    public static void main(String args[]) {

        double distance = 240.0;
        double mileage = 16.0;
        double petrolPrice = 96.0;
        int friends = 4;

        double fuelNeeded = distance / mileage;

        double totalFuelCost = fuelNeeded * petrolPrice;

        double sharePerHead = totalFuelCost / friends;

        System.out.println("Fuel Needed : " + fuelNeeded + " L");
        System.out.println("Total Fuel Cost: Rs " + totalFuelCost);
        System.out.println("Share Per Head : Rs " + sharePerHead);
    }
}
