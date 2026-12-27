package ru.aston.hometask.patterns.adapter;

public interface DeliveryAdapter {
    String getStatus(String orderId);

    // Сторонний/устаревший класс с несовместимым методом
    class LegacyApi {
        public String fetchByCode(int code) { return "В пути (код #" + code + ")"; }
    }

    // Сам адаптер
    class Adapter implements DeliveryAdapter {
        private final LegacyApi api = new LegacyApi();
        public String getStatus(String orderId) {
            return api.fetchByCode(Math.abs(orderId.hashCode() % 1000));
        }
    }
}
