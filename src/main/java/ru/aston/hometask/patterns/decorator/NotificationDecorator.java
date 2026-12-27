package ru.aston.hometask.patterns.decorator;

public interface NotificationDecorator {
    void send(String msg);

    class Email implements NotificationDecorator {
        public void send(String msg) { System.out.println("Email: " + msg); }
    }

    abstract class BaseDecorator implements NotificationDecorator {
        protected final NotificationDecorator message;
        public BaseDecorator(NotificationDecorator message) { this.message = message; }
        public void send(String msg) { message.send(msg); }
    }

    class Sms extends BaseDecorator {
        public Sms(NotificationDecorator message) { super(message); }
        public void send(String msg) {
            super.send(msg);
            System.out.println("SMS: " + msg);
        }
    }
}