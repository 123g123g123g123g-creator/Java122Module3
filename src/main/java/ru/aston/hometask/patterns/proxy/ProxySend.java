package ru.aston.hometask.patterns.proxy;


import java.util.HashMap;
import java.util.Map;

public interface ProxySend {
    String getReport(String id);

    class RealReport implements ProxySend {
        public String getReport(String id) {
            System.out.println("Генерация отчёта");
            try {
                Thread.sleep(10000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            return "Отчет #" + id;
        }
    }

    class CachedProxy implements ProxySend {
        private final RealReport real = new RealReport();
        private final Map<String, String> cache = new HashMap<>();

        public String getReport(String id) {
            return cache.computeIfAbsent(id, real::getReport);
        }
    }
}