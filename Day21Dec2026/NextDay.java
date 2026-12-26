package Day21Dec2026;

public class NextDay {

    public void calculate(int day, int month, int year) {

        int monthDays = 0;

        // Find number of days in the current month

        if (month == 1 || month == 3 || month == 5 ||
            month == 7 || month == 8 || month == 10 ||
            month == 12) {

            monthDays = 31;

        } else if (month == 4 || month == 6 ||
                   month == 9 || month == 11) {

            monthDays = 30;

        } else if (month == 2) {

            if ((year % 400 == 0) ||
                (year % 4 == 0 && year % 100 != 0)) {

                monthDays = 29;

            } else {

                monthDays = 28;
            }
        }


        if (day < monthDays) {

            day++;

        } else {

            day = 1;

            if (month == 12) {

                month = 1;
                year++;

            } else {

                month++;
            }
        }

        System.out.println("Next Date: " + day + "-" + month + "-" + year);
    }

    public static void main(String args[]) {

        NextDay obj = new NextDay();

        obj.calculate(28, 2, 2024);
    }
}
