package com.coreerp.coreerp.report.dto;

public class DashboardSummaryResponse {

    private long customerCount;
    private long productCount;
    private long totalStock;
    private long invoiceCount;
    private double totalRevenue;
    private long movementCount;

    public DashboardSummaryResponse(long customerCount,
            long productCount,
            long totalStock,
            long invoiceCount,
            double totalRevenue,
            long movementCount) {
        this.customerCount = customerCount;
        this.productCount = productCount;
        this.totalStock = totalStock;
        this.invoiceCount = invoiceCount;
        this.totalRevenue = totalRevenue;
        this.movementCount = movementCount;
    }

    public long getCustomerCount() {
        return customerCount;
    }

    public long getProductCount() {
        return productCount;
    }

    public long getTotalStock() {
        return totalStock;
    }

    public long getInvoiceCount() {
        return invoiceCount;
    }

    public double getTotalRevenue() {
        return totalRevenue;
    }

    public long getMovementCount() {
        return movementCount;
    }
}
