package Day22Dec2026;

public class SmartThermostat {

    public static void main(String[] args) {
        char Season = 'S';
        double Temp = 26;
        String Mode = "";
        double TargetTemp = 0;

        if(Season == 'S') {

            if(Temp > 28) {
                Mode = "High Cool";
                TargetTemp = 22;
            }
            else if(Temp >= 23 && Temp <= 28) {
                Mode = "Eco Cool";
                TargetTemp = 24;
            }
            else {
                Mode = "Fan Only";
                TargetTemp = Temp;
            }
            System.out.println("Season: Summer");
        }
        else if(Season == 'W') {

            if(Temp < 16) {
                Mode = "High Heat";
                TargetTemp = 24;
            }
            else if(Temp >= 16 && Temp <= 22) {
                Mode = "Eco Heat";
                TargetTemp = 22;
            }
            else {
                Mode = "Fan Only";
                TargetTemp = Temp;
            }
            System.out.println("Season: Winter");
        }

        else {
            System.out.println("Invalid Season");
        }
        System.out.println("Temp: " + Temp + " C");
        System.out.println("Mode: " + Mode);
        System.out.println("Recommended Target Temperature: " + TargetTemp + " C");
    }
}
