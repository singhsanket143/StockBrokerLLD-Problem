package src;


import java.util.Date;

import src.utils.Value;

public class StockValue {

    private final Value value;
    private final Date timestamp;
    public StockValue(Value value, Date timestamp) {
        this.value = value;
        this.timestamp = timestamp;
    }

    public Value getValue() {
        return value;
    }

    public Date getTimestamp() {
        return timestamp;
    }
    
}
