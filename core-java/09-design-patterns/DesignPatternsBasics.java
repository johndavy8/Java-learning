import java.util.*;

/**
 * Design Patterns — Most Asked in Interviews
 * 
 * Topics covered:
 * - Singleton (Eager, Lazy, Thread-safe, Enum)
 * - Factory
 * - Builder
 * - Observer
 * - Strategy
 */
public class DesignPatternsBasics {

    public static void main(String[] args) {

        // ==========================================
        // 1. SINGLETON — Only one instance
        // ==========================================
        System.out.println("=== Singleton ===");
        DatabaseConnection db1 = DatabaseConnection.getInstance();
        DatabaseConnection db2 = DatabaseConnection.getInstance();
        System.out.println("Same instance? " + (db1 == db2)); // true

        // Enum Singleton (recommended by Joshua Bloch)
        System.out.println("Enum Singleton: " + AppConfig.INSTANCE.getAppName());

        // ==========================================
        // 2. FACTORY — Create objects without exposing creation logic
        // ==========================================
        System.out.println("\n=== Factory ===");
        Notification email = NotificationFactory.create("EMAIL");
        Notification sms = NotificationFactory.create("SMS");
        email.send("Hello!");
        sms.send("Hi there!");

        // ==========================================
        // 3. BUILDER — Step-by-step construction
        // ==========================================
        System.out.println("\n=== Builder ===");
        User user = new User.Builder("John", "john@email.com")
                .age(25)
                .phone("123-456-7890")
                .address("123 Main St")
                .build();
        System.out.println(user);

        // ==========================================
        // 4. OBSERVER — Pub-sub pattern
        // ==========================================
        System.out.println("\n=== Observer ===");
        NewsAgency agency = new NewsAgency();
        agency.subscribe(news -> System.out.println("  Subscriber 1: " + news));
        agency.subscribe(news -> System.out.println("  Subscriber 2: " + news));
        agency.publish("Breaking: Java 25 Released!");

        // ==========================================
        // 5. STRATEGY — Swap algorithms at runtime
        // ==========================================
        System.out.println("\n=== Strategy ===");
        PaymentProcessor processor = new PaymentProcessor();

        processor.setStrategy(amount -> System.out.println("  Paid $" + amount + " via Credit Card"));
        processor.pay(100);

        processor.setStrategy(amount -> System.out.println("  Paid $" + amount + " via PayPal"));
        processor.pay(200);
    }
}

// ==========================================
// SINGLETON — Thread-safe with double-checked locking
// ==========================================
class DatabaseConnection {
    private static volatile DatabaseConnection instance;

    private DatabaseConnection() {
        System.out.println("DB Connection created");
    }

    public static DatabaseConnection getInstance() {
        if (instance == null) { // first check (no lock)
            synchronized (DatabaseConnection.class) {
                if (instance == null) { // second check (with lock)
                    instance = new DatabaseConnection();
                }
            }
        }
        return instance;
    }
}

// Enum Singleton — simplest & safest
enum AppConfig {
    INSTANCE;

    public String getAppName() {
        return "Java Learning App";
    }
}

// ==========================================
// FACTORY
// ==========================================
interface Notification {
    void send(String message);
}

class NotificationFactory {
    public static Notification create(String type) {
        return switch (type.toUpperCase()) {
            case "EMAIL" -> msg -> System.out.println("  📧 Email: " + msg);
            case "SMS" -> msg -> System.out.println("  📱 SMS: " + msg);
            case "PUSH" -> msg -> System.out.println("  🔔 Push: " + msg);
            default -> throw new IllegalArgumentException("Unknown type: " + type);
        };
    }
}

// ==========================================
// BUILDER
// ==========================================
class User {
    private final String name;
    private final String email;
    private final int age;
    private final String phone;
    private final String address;

    private User(Builder builder) {
        this.name = builder.name;
        this.email = builder.email;
        this.age = builder.age;
        this.phone = builder.phone;
        this.address = builder.address;
    }

    @Override
    public String toString() {
        return "User{name='" + name + "', email='" + email + "', age=" + age +
                ", phone='" + phone + "', address='" + address + "'}";
    }

    static class Builder {
        private final String name; // required
        private final String email; // required
        private int age;
        private String phone;
        private String address;

        public Builder(String name, String email) {
            this.name = name;
            this.email = email;
        }

        public Builder age(int age) {
            this.age = age;
            return this;
        }

        public Builder phone(String phone) {
            this.phone = phone;
            return this;
        }

        public Builder address(String address) {
            this.address = address;
            return this;
        }

        public User build() {
            return new User(this);
        }
    }
}

// ==========================================
// OBSERVER
// ==========================================
interface Subscriber {
    void onEvent(String data);
}

class NewsAgency {
    private final List<Subscriber> subscribers = new ArrayList<>();

    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    public void publish(String news) {
        System.out.println("Publishing: " + news);
        subscribers.forEach(s -> s.onEvent(news));
    }
}

// ==========================================
// STRATEGY
// ==========================================
interface PaymentStrategy {
    void pay(double amount);
}

class PaymentProcessor {
    private PaymentStrategy strategy;

    public void setStrategy(PaymentStrategy strategy) {
        this.strategy = strategy;
    }

    public void pay(double amount) {
        strategy.pay(amount);
    }
}
