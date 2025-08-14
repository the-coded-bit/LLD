package ObserverPattern.Observable;

import ObserverPattern.Observer.NotificationAlertObserver;

// this interface is used to observer the state of stock of products
public interface StockObservable {
    void addObserver(NotificationAlertObserver notificationAlertObserver);
    void removeObserver(NotificationAlertObserver notificationAlertObserver);
    void notifyObservers();
    void setStockCount(int newStockCount);
    int getStockCount();
    String getProductName();
}
