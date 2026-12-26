package Day21Dec2026;

public class ClockAngle {

    public void calculate(int hour, int minute) {

        double HourAngle = (hour) * 30 + minute * 0.5;
        double MinuteAngle = minute * 6;

        double Difference = Math.abs(HourAngle - MinuteAngle);
        double SmallerAngle;

        if (Difference > 180) {
            SmallerAngle = 360 - Difference;
        } else {
            SmallerAngle = Difference;
        }

        System.out.println("Smaller Hand Angle at " + hour + ":" + minute+ " = " + SmallerAngle + " degrees");
    }

    public static void main(String args[]) {

        ClockAngle obj = new ClockAngle();
        obj.calculate(3, 30);
    }
}
