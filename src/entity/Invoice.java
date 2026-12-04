package entity;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class Invoice {
    private int id;
    private int customerId;
    private int vehicleId;
    private Timestamp invoiceDate;
    private List<InvoiceDetail> details = new ArrayList<>();

    public Invoice(int id, int customerId, int vehicleId, Timestamp invoiceDate) {
        this.id = id;
        this.customerId = customerId;
        this.vehicleId = vehicleId;
        this.invoiceDate = invoiceDate;
    }

    public void addDetail(InvoiceDetail detail) {
        details.add(detail);
    }

    public BigDecimal getTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (InvoiceDetail detail : details) {
            total = total.add(detail.getLineTotal());
        }
        return total;
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();
        result.append("Invoice #").append(id)
                .append(" | Customer ID: ").append(customerId)
                .append(" | Vehicle ID: ").append(vehicleId)
                .append(" | Date: ").append(invoiceDate).append('\n');
        for (InvoiceDetail detail : details) {
            result.append(detail).append('\n');
        }
        result.append("  GRAND TOTAL: ₹").append(getTotal());
        return result.toString();
    }
}
