package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class EmailNotificationObserver implements NotificationAlertObserver{
    String emailId;
    StockObservable observable;

    public EmailNotificationObserver(String emailId, StockObservable observable) {
        this.emailId = emailId;
        this.observable = observable;
    }

    @Override
    public void update() {
        // mail sending logic
        System.out.println("Sending mail for..." + observable.getProductName() + " with current stock of = " + observable.getStockCount());
    }
}
