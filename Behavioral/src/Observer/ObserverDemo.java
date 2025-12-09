package Observer;

//One-to-many dependency. When one object changes, all observers are notified.
// Use When:
//Event-driven systems: UI, Notifications, Messaging
//Publish-Subscribe scenarios

//Subject maintains a list of Observers.
//Observers implement update() to receive notifications.
//When the state changes (addNews()), notifyObservers() automatically informs all observers.

public class ObserverDemo {
    public static void main(String[] args) {
        NewsPublish publisher = new NewsPublish();

        Observer emailSubscriber = new EmailSubscriber("john@example.com");
        Observer smsSubscriber = new SmsSubscriber("1234567890");

        publisher.addObserver(emailSubscriber);
        publisher.addObserver(smsSubscriber);

        // Publish news
        publisher.addNews("Holiday discount offers available!!");
        publisher.notifyObservers();
    }
}
