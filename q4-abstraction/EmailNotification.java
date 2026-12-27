// Name: Matthew Bondzie | Student ID: 22479024 | Question 4
public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Email";
    }

    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        if (address == null) {
            return false;
        }
        int at = address.indexOf('@');
        return at > 0 && address.lastIndexOf('.') > at;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email for " + getRecipient() + " will go out on " + dateTime;
    }
}
