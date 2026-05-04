package weeklyassignment;

abstract class Payment {
    double amount;

    Payment(double amount) {
        this.amount = amount;
    }

    abstract void makePayment();

    void paymentDetails() {
        System.out.println("Payment Amount: " + amount);
    }
}

class CreditCardPayment extends Payment {
    String cardNumber;

    CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    void makePayment() {
        System.out.println("Paid " + amount + " using Credit Card ending with " 
                           + cardNumber.substring(cardNumber.length() - 4));
    }
}

class UPIPayment extends Payment {
    String upiId;

    UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    void makePayment() {
        System.out.println("Paid " + amount + " using UPI ID: " + upiId);
    }
}

public class Abstract_Program {
    public static void main(String[] args) {
        Payment p1 = new CreditCardPayment(5000, "98761234");
        p1.paymentDetails();
        p1.makePayment();

        Payment p2 = new UPIPayment(1500, "user@upi");
        p2.paymentDetails();
        p2.makePayment();
    }
}
