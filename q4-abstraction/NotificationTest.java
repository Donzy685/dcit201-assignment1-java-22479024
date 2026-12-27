// Name: Matthew Bondzie | Student ID: 22479024 | Question 4
public class NotificationTest {
    public static void main(String[] args) {
        String longSms = "The Bursar's office has extended the school fees payment deadline to the end "
                + "of the month. Students who have not paid should visit the office with their "
                + "receipts and student ID cards before the new date, to avoid any penalties.";
        System.out.println("Length of the long SMS: " + longSms.length());

        NotificationService service = new NotificationService();
        service.add(new SmsNotification("0555666777", "Your fees receipt is ready."));
        service.add(new SmsNotification("0201112223", longSms));
        service.add(new SmsNotification("05556667", "Too few digits."));
        service.add(new EmailNotification("bursar@ug.edu.gh", "Fees deadline extended to month end."));
        service.add(new EmailNotification("bursar.ug.edu.gh", "There is no @ in this address."));
        service.add(new PushNotification("tok_Zx81Qm20LpR7", "Your receipt is ready in the app."));
        service.add(new PushNotification("tok_123", "Token is too short."));

        System.out.println("--- sending ---");
        double total = service.sendAll();
        System.out.println("Total cost: GHS " + String.format("%.2f", total));

        System.out.println("--- scheduling ---");
        service.scheduleAll("2026-12-29 07:45");
    }
}
