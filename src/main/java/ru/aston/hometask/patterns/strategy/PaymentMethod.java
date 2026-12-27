package ru.aston.hometask.patterns.strategy;


public interface PaymentMethod {
    void pay(double amount);

    class Card implements PaymentMethod {
        public void pay(double amount) { System.out.println("Оплата картой: " + amount); }
    }

    class Emoney implements PaymentMethod {
        public void pay(double amount) { System.out.println("Оплата онлайн: " + amount); }
    }

    class Context {
        private PaymentMethod strategy;
        public void setStrategy(PaymentMethod strategy) { this.strategy = strategy; }
        public void execute(double amount) { strategy.pay(amount); }
    }
}