/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q4 - Abstraction
 */
public abstract class Notification {

    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient == null ? "" : recipient.trim();
        this.message = message == null ? "" : message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();

    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid recipient for " + getChannel()
                    + " (" + recipient + ").";
        }

        String preview = message.length() > 30
                ? message.substring(0, 30) + "..." : message;
        return getChannel() + " to " + recipient + ": \"" + preview
                + "\" | Cost: GHS " + String.format(java.util.Locale.US, "%.2f", getCost());
    }
}
