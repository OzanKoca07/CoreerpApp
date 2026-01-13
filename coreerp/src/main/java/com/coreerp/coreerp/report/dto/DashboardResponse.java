package com.coreerp.coreerp.report.dto;

public record DashboardResponse(
        long invoiceCount,
        double totalInvoiceAmount,
        long stockMovementCount) {
}
