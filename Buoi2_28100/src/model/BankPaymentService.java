package model;

public class BankPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Đã thanh toán " + amount + " qua Ngân hàng.");
    }
}