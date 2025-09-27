package src.publishers;

import java.util.Date;

import src.subscribers.Subscriber;
import src.utils.StockSymbol;
import src.utils.Value;

public interface ExchangePublisher {
    void subscribe(Subscriber s);
    void unsubscribe(Subscriber s);
    void notify(Value value, StockSymbol stockSymbol, Date timestamp);
}
