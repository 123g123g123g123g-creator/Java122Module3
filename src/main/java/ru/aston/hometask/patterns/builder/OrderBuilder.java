package ru.aston.hometask.patterns.builder;

public class OrderBuilder {
    public final String id;
    public final double amount;
    public final boolean express;

    private OrderBuilder(Builder builder) {
        this.id = builder.id;
        this.amount = builder.amount;
        this.express = builder.express;
    }

    public static class Builder {
        private final String id;
        private double amount;
        private boolean express;

        public Builder(String id) { this.id = id; }
        public Builder amount(double amount) { this.amount = amount; return this; }
        public Builder express(boolean express) { this.express = express; return this; }
        public OrderBuilder build() { return new OrderBuilder(this); }
    }

    @Override
    public String toString() {
        return "OrderBuilder{" +
                "id='" + id + '\'' +
                ", amount=" + amount +
                ", express=" + express +
                '}';
    }
}
