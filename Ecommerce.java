
abstract class Payment {

    final int transactionId;
    double amount;

    Payment(int transactionId, double amount) {
        this.transactionId = transactionId;
        this.amount = amount;
    }

    void validateTransaction() {
        if (amount > 0) {
            System.out.println("Transaction Validated");
        } else {
            System.out.println("Invalid Amount");
        }
    }

    abstract void processPayment();
}

class CreditCard extends Payment {

    CreditCard(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Credit Card Payment Processed");
        System.out.println("Amount: " + amount);
    }
}

class UPI extends Payment {

    UPI(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("UPI Payment Processed");
        System.out.println("Amount: " + amount);
    }
}

class NetBanking extends Payment {

    NetBanking(int transactionId, double amount) {
        super(transactionId, amount);
    }

    @Override
    void processPayment() {
        validateTransaction();
        System.out.println("Net Banking Payment Processed");
        System.out.println("Amount: " + amount);
    }
}

public class Ecommerce {
    public static void main(String[] args) {

        CreditCard c = new CreditCard(101, 5000);
        UPI u = new UPI(102, 2000);
        NetBanking n = new NetBanking(103, 3000);

        c.processPayment();

        System.out.println();

        u.processPayment();

        System.out.println();

        n.processPayment();
    }
}
