// Name: Matthew Bondzie | Student ID: 22479024 | Question 4
public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        String number = getRecipient();
        return number != null
                && number.length() == 10
                && number.startsWith("0")
                && number.chars().allMatch(Character::isDigit);
    }

    @Override
    public double getCost() {
        int length = getMessage().length();
        int parts = length / 160 + (length % 160 == 0 ? 0 : 1);
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS for " + getRecipient() + " will go out on " + dateTime;
    }
}
