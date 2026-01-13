package com.coreerp.coreerp.report.dto;

public record LowStockResponse(
        Long productId,
        String name,
        int stock,
        int lowStockThreshold) {
}
