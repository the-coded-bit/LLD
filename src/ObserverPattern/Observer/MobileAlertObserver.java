package ObserverPattern.Observer;

import ObserverPattern.Observable.StockObservable;

public class MobileAlertObserver implements NotificationAlertObserver{
    StockObservable observable;
    String phoneNumber;

    public MobileAlertObserver(String phoneNumber, StockObservable observable) {
        this.observable = observable;
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void update() {
        System.out.println("Sending mobile notification for " + this.observable.getProductName() + " to number " + this.phoneNumber + " with stock count = " + observable.getStockCount());
    }
}
