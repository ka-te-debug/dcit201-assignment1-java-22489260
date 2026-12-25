
/*
Name: kate Anane
Student ID: 22489260
Question: 4 - Abstraction
*/

public class NotificationTest {

    public static void main(String[] args) {

        NotificationService service = new NotificationService();

        // Valid SMS
        SmsNotification sms = new SmsNotification(
                "0241234567",
                "Your examination results are ready.");

        // Valid Email
        EmailNotification email = new EmailNotification(
                "student@gmail.com",
                "Your registration was successful.");

        // Valid Push Notification
        PushNotification push = new PushNotification(
                "tok_1234567890",
                "You have received a new announcement.");

        // Invalid SMS recipient
        SmsNotification invalidSms = new SmsNotification(
                "12345",
                "This message should fail.");

        // SMS longer than 160 characters
        String longMessage =
                "Dear student, please be informed that "
                + "your department has scheduled an important "
                + "academic meeting. All students are expected "
                + "to attend and participate in the discussion "
                + "about the upcoming academic activities.";

        SmsNotification longSms = new SmsNotification(
                "0551234567", longMessage);

        // Add notifications
        service.add(sms);
        service.add(email);
        service.add(push);
        service.add(invalidSms);
        service.add(longSms);

        // Send all notifications
        System.out.println("NOTIFICATION REPORT");
        System.out.println("==============================");

        double totalCost = service.sendAll();

        System.out.println("==============================");
        System.out.printf("Total Cost: GHS %.2f%n", totalCost);

        // Schedule notifications
        System.out.println("\nSCHEDULED NOTIFICATIONS");
        System.out.println("==============================");

        service.scheduleAll("2026-12-30 10:00 AM");
    }
}
