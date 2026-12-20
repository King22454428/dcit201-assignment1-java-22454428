/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q4 - Abstraction
 */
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
        int atPosition = address.indexOf('@');
        int dotPosition = address.indexOf('.', atPosition + 1);
        return atPosition > 0 && dotPosition > atPosition + 1
                && dotPosition < address.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (dateTime == null || dateTime.isBlank()) {
            return "Email schedule failed: date and time are required.";
        }
        return "Email to " + getRecipient() + " scheduled for " + dateTime + ".";
    }
}
