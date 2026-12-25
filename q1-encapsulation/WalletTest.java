
/*
Name: Kate Anane
Student ID: 22489260
Question: 1 - Encapsulation
*/

public class WalletTest {

    public static void main(String[] args) {

        // Create two wallets
        MoMoWallet wallet1 = new MoMoWallet(
                "Ama Mensah", "0241234567", "1234");

        MoMoWallet wallet2 = new MoMoWallet(
                "Kofi Mensah", "0559876543", "5678");

        // Test valid deposit
        System.out.println("Valid deposit: "
                + wallet1.deposit(7000));

        // Test invalid deposit
        System.out.println("Invalid deposit: "
                + wallet1.deposit(-50));

        // Test withdrawal with wrong PIN
        System.out.println("Wrong PIN withdrawal: "
                + wallet1.withdraw(200, "9999"));

        // Test successful withdrawal
        System.out.println("Successful withdrawal: "
                + wallet1.withdraw(500, "1234"));

        // Test transfer
        System.out.println("Successful transfer: "
                + wallet1.transfer(wallet2, 300, "1234"));

        // Test withdrawal larger than balance
        System.out.println("Withdrawal above balance: "
                + wallet1.withdraw(10000, "1234"));

        // Test daily withdrawal limit
        System.out.println("Daily limit exceeded: "
                + wallet1.withdraw(4500, "1234"));

        // Test PIN change
        System.out.println("PIN changed: "
                + wallet1.changePin("1234", "4321"));

        // Test withdrawal using new PIN
        System.out.println("Withdrawal with new PIN: "
                + wallet1.withdraw(100, "4321"));

        // Test invalid phone number
        try {
            new MoMoWallet("Invalid User", "123456", "1234");
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid phone number caught: "
                    + e.getMessage());
        }

        // Display both wallets
        System.out.println("\nFinal Wallet Details:");
        System.out.println(wallet1);
        System.out.println(wallet2);

        // Display transaction counts
        System.out.println("Wallet 1 transactions: "
                + wallet1.getTransactionCount());

        System.out.println("Wallet 2 transactions: "
                + wallet2.getTransactionCount());
    }

    static class MoMoWallet {
        private final String ownerName;
        private final String phoneNumber;
        private String pin;
        private double balance;
        private int transactionCount;
        private double withdrawnToday;

        MoMoWallet(String ownerName, String phoneNumber, String pin) {
            if (phoneNumber == null || !phoneNumber.matches("0\\d{9}")) {
                throw new IllegalArgumentException("Invalid phone number");
            }
            if (pin == null || !pin.matches("\\d{4}")) {
                throw new IllegalArgumentException("Invalid PIN");
            }
            this.ownerName = ownerName;
            this.phoneNumber = phoneNumber;
            this.pin = pin;
        }

        boolean deposit(double amount) {
            if (amount <= 0) return false;
            balance += amount;
            transactionCount++;
            return true;
        }

        boolean withdraw(double amount, String enteredPin) {
            if (!pin.equals(enteredPin) || amount <= 0 || amount > balance
                    || withdrawnToday + amount > 5000) return false;
            balance -= amount;
            withdrawnToday += amount;
            transactionCount++;
            return true;
        }

        boolean transfer(MoMoWallet destination, double amount, String enteredPin) {
            if (destination == null || !pin.equals(enteredPin)
                    || amount <= 0 || amount > balance
                    || withdrawnToday + amount > 5000) return false;
            balance -= amount;
            destination.balance += amount;
            destination.transactionCount++;
            withdrawnToday += amount;
            transactionCount++;
            return true;
        }

        boolean changePin(String oldPin, String newPin) {
            if (!pin.equals(oldPin) || newPin == null || !newPin.matches("\\d{4}")) return false;
            pin = newPin;
            return true;
        }

        int getTransactionCount() {
            return transactionCount;
        }

        @Override
        public String toString() {
            return "Owner: " + ownerName + ", Phone: " + phoneNumber
                    + ", Balance: " + balance;
        }
    }
}
