package model;

public class MoMoPaymentService implements PaymentService {
    @Override
    public void pay(double amount) {
        System.out.println("Đã thanh toán " + amount + " qua MoMo.");
    }
}