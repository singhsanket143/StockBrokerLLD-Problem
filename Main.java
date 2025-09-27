
import src.publishers.ExchangePublisher;
import src.publishers.IndianStockExchangePublisher;
import src.subscribers.StockSubscriber;
import src.subscribers.Subscriber;
import src.utils.Currency;
import src.utils.StockSymbol;
import src.utils.Value;

public class Main {
    public static void main(String[] args) {
        ExchangePublisher nse = new IndianStockExchangePublisher("NSE");
        ExchangePublisher bse = new IndianStockExchangePublisher("BSE");

        Subscriber s1 = new StockSubscriber();

        nse.subscribe(s1);
        bse.subscribe(s1);

        nse.notify(new Value(Currency.INR  , 100), StockSymbol.GOOGL, new java.util.Date());
        bse.notify(new Value(Currency.INR  , 200), StockSymbol.AAPL, new java.util.Date());


        bse.notify(new Value(Currency.INR  , 150), StockSymbol.GOOGL, new java.util.Date(System.currentTimeMillis() - 100000));

        s1.displayStockData();
    }
}