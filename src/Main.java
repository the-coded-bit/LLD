import ObserverPattern.Observable.HpLaptopStockObservable;
import ObserverPattern.Observable.IphoneStockObservable;
import ObserverPattern.Observable.StockObservable;
import ObserverPattern.Observer.EmailNotificationObserver;
import ObserverPattern.Observer.MobileAlertObserver;
import ObserverPattern.Observer.NotificationAlertObserver;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        StockObservable iphoneStockObservable = new IphoneStockObservable();
        StockObservable hpLaptopStockObservable = new HpLaptopStockObservable();

        NotificationAlertObserver emailObserver1 = new EmailNotificationObserver("arpit.gupta@gmail.com", iphoneStockObservable);
        NotificationAlertObserver emailObserver2 = new EmailNotificationObserver("aastha.gupta@gmail.com", iphoneStockObservable);
        NotificationAlertObserver emailObserver3 = new EmailNotificationObserver("sunil.gupta@gmail.com", iphoneStockObservable);
        NotificationAlertObserver emailObserver4 = new EmailNotificationObserver("pratima.gupta@gmail.com", iphoneStockObservable);
        NotificationAlertObserver mobileObserver = new MobileAlertObserver("8528571020", hpLaptopStockObservable);

        System.out.println(iphoneStockObservable.getStockCount());
        System.out.println(hpLaptopStockObservable.getStockCount());

        iphoneStockObservable.addObserver(emailObserver1);
        iphoneStockObservable.addObserver(emailObserver2);
        hpLaptopStockObservable.addObserver(mobileObserver);

        iphoneStockObservable.setStockCount(20);

        System.out.println(iphoneStockObservable.getStockCount());
        System.out.println(hpLaptopStockObservable.getStockCount());


    }
}