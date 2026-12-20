/*
 * Name: Kingsley Edudzi Gbeve
 * Student ID: 22454428
 * Question: Q4 - Abstraction
 */
public class NotificationTest {

    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longMessage = ("The faculty office will hold a student briefing on Friday. "
                + "Please check your course portal for the venue, programme and any changes. ")
                .repeat(2);

        service.add(new SmsNotification("0241234567",
                "Your registration has been received. Thank you."));
        service.add(new EmailNotification("ama.mensah@example.com",
                "Your course registration details are now available in the student portal."));
        service.add(new PushNotification("tok_ABC12345678",
                "A new notice has been posted by your faculty."));
        service.add(new EmailNotification("invalid-email",
                "This message has an invalid email recipient."));
        service.add(new SmsNotification("0559876543", longMessage));

        System.out.println("Q4: STUDENT NOTIFICATION SERVICE TEST");
        double totalCost = service.sendAll();
        System.out.printf("Total cost of valid notifications: GHS %.2f%n", totalCost);

        System.out.println("\nScheduled notifications:");
        service.scheduleAll("2026-12-21 09:00");
    }
}
