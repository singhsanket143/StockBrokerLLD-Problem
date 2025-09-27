package src.utils;

public class Value {
    private final Currency currency;
    private final double amount;
    public Value(Currency currency, double amount) {
        this.currency = currency;
        this.amount = amount;
    }

    public Currency getCurrency() {
        return currency;
    }

    public double getAmount() {
        return amount;
    }
}
