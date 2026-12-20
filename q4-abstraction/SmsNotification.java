/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q4 - Abstraction
 */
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
        return getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        double messageParts = Math.ceil(getMessage().length() / 160.0);
        return messageParts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (dateTime == null || dateTime.isBlank()) {
            return "SMS schedule failed: date and time are required.";
        }
        return "SMS to " + getRecipient() + " scheduled for " + dateTime + ".";
    }
}
