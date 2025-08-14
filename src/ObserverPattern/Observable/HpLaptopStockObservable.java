package ObserverPattern.Observable;

import ObserverPattern.Observer.NotificationAlertObserver;

import java.util.ArrayList;
import java.util.List;

public class HpLaptopStockObservable implements StockObservable{
    List<NotificationAlertObserver> observersList = new ArrayList<>();
    int hpLaptopStockCount = 0;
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
        for(NotificationAlertObserver obj: observersList) {
            obj.update();
        }
    }

    @Override
    public void setStockCount(int newStockCount) {
        if(hpLaptopStockCount == 0) {
            notifyObservers();
        }
        hpLaptopStockCount += newStockCount;
    }

    @Override
    public int getStockCount() {
        return hpLaptopStockCount;
    }

    @Override
    public String getProductName() {
        return "Hp laptop";
    }
}
