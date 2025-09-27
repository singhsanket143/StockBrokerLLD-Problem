package src.subscribers;

import java.util.Date;

import src.utils.StockSymbol;
import src.utils.Value;

public interface Subscriber {

    void update(Value value, StockSymbol stockSymbol, Date timestamp);
    void displayStockData();
}
