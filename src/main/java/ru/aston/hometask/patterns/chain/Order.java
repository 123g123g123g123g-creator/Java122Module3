package ru.aston.hometask.patterns.chain;

public abstract class Order {
    private Order next;
    protected double amount;

    public Order linkWith(Order next) {
        this.next = next;
        return next;
    }

    public void check(double amount) {
        if (handle(amount) && next != null) {
            next.check(amount);
        }
    }

    protected abstract boolean handle(double amount);

    public static class AuthCheck extends Order {
        @Override
        protected boolean handle(double amount) {
            System.out.println("1. Авторизация пройдена");
            return true;
        }
    }

    public static class AmountCheck extends Order {
        @Override
        protected boolean handle(double amount) {
            System.out.println("2. Сумма корректна: " + (amount > 0));
            return amount > 0;
        }
    }
}