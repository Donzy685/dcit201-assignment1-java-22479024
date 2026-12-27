// Name: Matthew Bondzie | Student ID: 22479024 | Question 3
public class HourlyEmployee extends Employee {
    private final double hourlyRate;
    private final double hoursWorked;

    public HourlyEmployee(String name, String staffId, double hourlyRate, double hoursWorked) {
        super(name, staffId, 0);
        this.hourlyRate = hourlyRate;
        this.hoursWorked = hoursWorked;
    }

    public double getHoursWorked() { return hoursWorked; }

    @Override
    public double calculatePay() {
        double pay = 0;
        if (hoursWorked > 160) {
            pay = 160 * hourlyRate + (hoursWorked - 160) * hourlyRate * 1.5;
        } else {
            pay = hoursWorked * hourlyRate;
        }
        return pay;
    }

    @Override
    public String getRole() {
        return "Hourly";
    }
}
