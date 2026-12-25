
/*
Name: kate Anane
Student ID: 22489260
Question: 4 - Abstraction
*/

public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push Notification";
    }

    @Override
    public boolean isValidRecipient() {
        return getRecipient() != null
                && getRecipient().startsWith("tok_")
                && getRecipient().length() >= 12;
    }

    @Override
    public double getCost() {
        return 0.0;
    }
}
