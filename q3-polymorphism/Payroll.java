// Name: Matthew Bondzie | Student ID: 22479024 | Question 3
public class Payroll {
    public static double totalPayroll(Employee[] staff) {
        double total = 0;
        for (Employee member : staff) {
            total += member.calculatePay();
        }
        return total;
    }

    public static double calculateBonus(Employee e) {
        return calculateBonus(e, 10);
    }

    public static double calculateBonus(Employee e, double percent) {
        return e.calculatePay() * percent / 100;
    }

    public static String describe(Employee e) {
        String text;
        if (e instanceof HourlyEmployee hourly) {
            text = hourly.getName() + " put in " + hourly.getHoursWorked() + " hours";
        } else if (e instanceof CommissionEmployee commission) {
            text = commission.getName() + " made sales of GHS "
                    + String.format("%.2f", commission.getSalesTotal());
        } else {
            text = e.getName() + " receives a fixed amount";
        }
        return text;
    }
}
