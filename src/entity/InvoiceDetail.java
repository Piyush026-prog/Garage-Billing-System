package entity;

import java.math.BigDecimal;

public class InvoiceDetail {
    private int serviceId;
    private String serviceDescription;
    private int quantity;
    private BigDecimal unitPrice;

    public InvoiceDetail(int serviceId, String serviceDescription,
                         int quantity, BigDecimal unitPrice) {
        this.serviceId = serviceId;
        this.serviceDescription = serviceDescription;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public int getServiceId() { return serviceId; }
    public String getServiceDescription() { return serviceDescription; }
    public int getQuantity() { return quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }

    public BigDecimal getLineTotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "  " + serviceDescription + " | Qty: " + quantity
                + " | Unit price: ₹" + unitPrice
                + " | Total: ₹" + getLineTotal();
    }
}
