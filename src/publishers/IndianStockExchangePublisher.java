package src.publishers;

import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

import src.subscribers.Subscriber;
import src.utils.StockSymbol;
import src.utils.Value;

public class IndianStockExchangePublisher implements ExchangePublisher {
    private List<Subscriber> subscribers;
    private final String exchangeName;

    public IndianStockExchangePublisher(String exchangeName) {
        this.exchangeName = exchangeName;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void subscribe(Subscriber s) {
        subscribers.add(s);
    }

    @Override
    public void unsubscribe(Subscriber s) {
        subscribers.remove(s);
    }

    @Override
    public void notify(Value value, StockSymbol stockSymbol, java.util.Date timestamp) {
        for (Subscriber s : subscribers) {
            s.update(value, stockSymbol, timestamp);
        }
    }
}
