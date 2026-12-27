// Name: Matthew Bondzie | Student ID: 22479024 | Question 4
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> all = new ArrayList<>();

    public void add(Notification n) {
        all.add(n);
    }

    public double sendAll() {
        double cost = 0;
        for (Notification n : all) {
            System.out.println(n.send());
            if (n.isValidRecipient()) {
                cost += n.getCost();
            }
        }
        return cost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification n : all) {
            if (n instanceof Schedulable s && n.isValidRecipient()) {
                System.out.println(s.schedule(dateTime));
            }
        }
    }
}
