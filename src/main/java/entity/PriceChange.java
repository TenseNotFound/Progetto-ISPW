package entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class PriceChange {
    private final double oldPrice;
    private final double newPrice;
    private final LocalDateTime dateTime;
    private final String changedBy;

    public PriceChange(double oldPrice, double newPrice, LocalDateTime dateTime, String changedBy){
        this.oldPrice = oldPrice;
        this.newPrice = newPrice;
        this.dateTime = Objects.requireNonNull(dateTime, "Date must be not null!");
        this.changedBy = Objects.requireNonNull(changedBy, "User must be not null!");
    }

    public double getOldPrice(){ return this.oldPrice;}

    public double getNewPrice(){ return this.newPrice;}

    public LocalDateTime getDateTime(){ return this.dateTime;}

    public String getChangedBy(){ return this.changedBy;}
}
