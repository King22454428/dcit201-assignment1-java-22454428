/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q4 - Abstraction
 */
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push notification";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient().startsWith("tok_") && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
