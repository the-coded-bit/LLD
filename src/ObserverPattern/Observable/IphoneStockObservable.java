package ObserverPattern.Observable;

import ObserverPattern.Observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class IphoneStockObservable implements StockObservable{
    List<NotificationAlertObserver> observersList = new ArrayList<>();
    public int iphoneStockCount = 0;
    final String productName = "Iphone";

    @Override
    public void addObserver(NotificationAlertObserver notificationAlertObserver) {
        observersList.add(notificationAlertObserver);
    }

    @Override
    public void removeObserver(NotificationAlertObserver notificationAlertObserver) {
        observersList.remove(notificationAlertObserver);
    }

    @Override
    public void notifyObservers() {
        for(NotificationAlertObserver observer: observersList) {
            observer.update();
        }
    }

    @Override
    public void setStockCount(int newStockCount) {
        if(iphoneStockCount == 0) {
            notifyObservers();
        }
        iphoneStockCount += newStockCount;
    }

    @Override
    public int getStockCount() {
        return iphoneStockCount;
    }

    @Override
    public String getProductName() {
        return productName;
    }
}
