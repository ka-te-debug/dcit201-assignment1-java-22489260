
/*
Name: kate Anane
Student ID: 22489260
Question: 4 - Abstraction
*/

/*
Name: [Your Full Name]
Student ID: 22489260
Question: 4 - Abstraction
*/

public class SmsNotification extends Notification
        implements Schedulable {

    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    public String getChannel() {
        return "SMS";
    }

    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS scheduled for " + dateTime;
    }
}

