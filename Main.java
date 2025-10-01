abstract class PaymentMethod {
    protected String type;  
    protected String name;  
    public PaymentMethod(String type, String name) {
        this.type = type;
        this.name = name;
    }

    public abstract void pay(double amount);
}

class CreditCard extends PaymentMethod {
    public CreditCard() {
        super("Không dùng tiền mặt", "Thẻ tín dụng");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " bằng thẻ tín dụng.");
    }
}

class PayPal extends PaymentMethod {
    public PayPal() {
        super("Không dùng tiền mặt", "PayPal");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " qua PayPal.");
    }
}

class Cash extends PaymentMethod {
    public Cash() {
        super("Trực tiếp", "Tiền mặt");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " bằng tiền mặt.");
    }
}

class MoMo extends PaymentMethod {
    public MoMo() {
        super("Không dùng tiền mặt", "MoMo");
    }

    @Override
    public void pay(double amount) {
        System.out.println("Thanh toán " + amount + " qua MoMo.");
    }
}

class Order {
    private final String customerName;
    private final double amount;
    private final PaymentMethod paymentMethod;

    public Order(String customerName, double amount, PaymentMethod paymentMethod) {
        this.customerName = customerName;
        this.amount = amount;
        this.paymentMethod = paymentMethod;
    }

    public void checkout() {
        System.out.println("Khách hàng: " + customerName);
        paymentMethod.pay(amount);
        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {
        Order order1 = new Order("An", 200000, new CreditCard());
        Order order2 = new Order("Bình", 150000, new PayPal());
        Order order3 = new Order("Chi", 100000, new Cash());
        Order order4 = new Order("Dũng", 300000, new MoMo());

        order1.checkout();
        order2.checkout();
        order3.checkout();
        order4.checkout();
    }
}
