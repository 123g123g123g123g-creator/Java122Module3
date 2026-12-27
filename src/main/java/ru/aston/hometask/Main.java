package ru.aston.hometask;


import ru.aston.hometask.patterns.adapter.DeliveryAdapter;
import ru.aston.hometask.patterns.builder.OrderBuilder;
import ru.aston.hometask.patterns.chain.Order;
import ru.aston.hometask.patterns.decorator.NotificationDecorator;
import ru.aston.hometask.patterns.proxy.ProxySend;
import ru.aston.hometask.patterns.strategy.PaymentMethod;

public class Main {
    public static void main(String[] args) {
        // 1. Билдер
        OrderBuilder order = new OrderBuilder.Builder("ORD-1").amount(2500).express(true).build();
        System.out.println(order);

        // 2. Стратегия
        PaymentMethod.Context payment = new PaymentMethod.Context();
        payment.setStrategy(new PaymentMethod.Card());
        payment.execute(order.amount);

        // 3. Цепочка обязанностей
        Order chain = new Order.AuthCheck();
        chain.linkWith(new Order.AmountCheck());
        chain.check(order.amount);

        // 4. Декоратор
        NotificationDecorator notifier = new NotificationDecorator.Sms(new NotificationDecorator.Email());
        notifier.send("Заказ оформлен!");

        // 5. Адаптер
        DeliveryAdapter delivery = new DeliveryAdapter.Adapter();
        System.out.println("Доставка: " + delivery.getStatus(order.id));

        // 6. Прокси
        ProxySend proxy = new ProxySend.CachedProxy();
        System.out.println(proxy.getReport(order.id)); // из БД
        System.out.println(proxy.getReport(order.id)); // из кэша
    }
}