package entity;

import java.math.BigDecimal;

public class Service {
    private int id;
    private String description;
    private BigDecimal cost;

    public Service(int id, String description, BigDecimal cost) {
        this.id = id;
        this.description = description;
        this.cost = cost;
    }

    public int getId() { return id; }
    public String getDescription() { return description; }
    public BigDecimal getCost() { return cost; }

    @Override
    public String toString() {
        return "Service{id=" + id + ", description='" + description
                + "', cost=₹" + cost + "}";
    }
}
