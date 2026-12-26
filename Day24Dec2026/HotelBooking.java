package Day24Dec2026;

public class HotelBooking {

    public static void main(String[] args) {

        double StandardPrice = 2500;
        double DeluxePrice = 4000;
        double SuitePrice = 7000;

        char Room = 'D';
        int Nights = 3;

        boolean PeakSeason = true;
        boolean Weekend = true;
        boolean Breakfast = true;

        double BasePrice = 0;


        if(Room == 'S') {
            BasePrice = StandardPrice;
        }
        else if(Room == 'D') {
            BasePrice = DeluxePrice;
        }
        else if(Room == 'U') {
            BasePrice = SuitePrice;
        }
        else {
            System.out.println("Invalid Room Type");
            return;
        }


        if(PeakSeason) {
            BasePrice = BasePrice + (BasePrice * 0.25);
        }


        if(Weekend) {
            BasePrice = BasePrice + 500;
        }


        if(Breakfast) {
            BasePrice = BasePrice + 350;
        }
        double TotalBill = BasePrice * Nights;

        System.out.println("Nightly Rate : Rs "+ BasePrice);
        System.out.println("Night Total: Rs "+ TotalBill);
    }
}
