// Name: Matthew Bondzie | Student ID: 22479024 | Question 3
public class PayrollTest {
    public static void main(String[] args) {
        Employee[] staff = {
            new Employee("Akosua Mintah", "M301", 5500),
            new HourlyEmployee("Ibrahim Yakubu", "M302", 19.50, 172),
            new CommissionEmployee("Delali Kumah", "M303", 2200, 28000, 0.05),
            new Intern("Nana Yaa Pokua", "M304")
        };

        for (Employee e : staff) {
            System.out.println(e);
        }
        System.out.println();
        System.out.println("Total payroll: GHS " + String.format("%.2f", Payroll.totalPayroll(staff)));
        System.out.println("Bonus for " + staff[0].getName() + " (default 10%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0])));
        System.out.println("Bonus for " + staff[0].getName() + " (8%): GHS "
                + String.format("%.2f", Payroll.calculateBonus(staff[0], 8)));
        System.out.println();
        for (Employee e : staff) {
            System.out.println(Payroll.describe(e));
        }
        System.out.println();
        Employee halfTime = new HourlyEmployee("Joyce Baah", "M305", 19.50, 80);
        Employee boundary = new HourlyEmployee("Samuel Tei", "M306", 19.50, 160);
        System.out.println(halfTime);
        System.out.println(boundary);
    }
}
