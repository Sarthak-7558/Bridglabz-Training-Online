package Day21Dec2026;

public class FirstQuestion {

    public void calculate(double Salary) {

        double BaseTax = 0;
        double Cess = 0;
        double TakeHomeIncome = 0;

        if (Salary <= 300000) {
            BaseTax = 0;
        }
        else if (Salary <= 700000){
            BaseTax = (Salary - 300000) * 5 / 100;
        }
        else if (Salary <= 1200000)
        {
            BaseTax = (400000 * 5 / 100)+ (Salary - 700000) * 10 / 100;
        }
        else
        {
            BaseTax = (400000 * 5 / 100)+ (500000 * 10 / 100)+ (Salary - 1200000) * 15 / 100;
        }

        Cess = 4 * BaseTax / 100;
        double TotalTax = BaseTax + Cess;
        double NetTakeHomeIncome = Salary - TotalTax;

        System.out.println("Salary: " + Salary);

        System.out.println("Base Tax: " + BaseTax);

        System.out.println("Cess: " + Cess);

        System.out.println("Total Tax: " + TotalTax);
        
        System.out.println("Net Take Home Income: " + NetTakeHomeIncome);

    }

    public static void main(String args[]) {

        FirstQuestion obj = new FirstQuestion();
        obj.calculate(1400000);

    }
}
