// Name: Matthew Bondzie | Student ID: 22479024 | Question 4
public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() { return recipient; }
    public String getMessage() { return message; }

    public abstract String getChannel();
    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "[" + getChannel() + "] FAILED - bad recipient: " + recipient;
        }
        StringBuilder preview = new StringBuilder();
        if (message.length() > 30) {
            preview.append(message, 0, 30).append("...");
        } else {
            preview.append(message);
        }
        return "[" + getChannel() + "] " + recipient + " : " + preview
                + " : GHS " + String.format("%.2f", getCost());
    }
}
