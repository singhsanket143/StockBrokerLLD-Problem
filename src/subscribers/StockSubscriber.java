package src.subscribers;

import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import src.StockValue;
import src.utils.StockSymbol;
import src.utils.Value;

public class StockSubscriber implements Subscriber {
    
    Map<StockSymbol, StockValue> stockData; // in memory data store

    public StockSubscriber() {
        this.stockData = new HashMap<>();
    }

    @Override
    public void update(Value value, StockSymbol stockSymbol, Date newTimeStamp) {
        if(!stockData.containsKey(stockSymbol)) {
            stockData.put(stockSymbol, new StockValue(value, newTimeStamp));
        } else if(stockData.get(stockSymbol).getTimestamp().before(newTimeStamp)) {
            stockData.put(stockSymbol, new StockValue(value, newTimeStamp));
        } else {
            // ignore old data
            System.out.println("Ignoring old data for stock: " + stockSymbol);
        }


    }

    public void displayStockData() {
        for(Map.Entry<StockSymbol, StockValue> entry : stockData.entrySet()) {
            System.out.println("Stock: " + entry.getKey() + ", Value: " + entry.getValue().getValue().getAmount() + ", Timestamp: " + entry.getValue().getTimestamp());
        }
    }

    
}
