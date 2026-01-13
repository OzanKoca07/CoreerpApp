package com.coreerp.coreerp.report.dto;

public record TopProductResponse(
        Long productId,
        String name,
        long totalSold) {
}
