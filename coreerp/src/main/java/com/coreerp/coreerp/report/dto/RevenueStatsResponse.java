// src/main/java/com/coreerp/coreerp/report/dto/RevenueStatsResponse.java
package com.coreerp.coreerp.report.dto;

public class RevenueStatsResponse {

        private final double todayRevenue;
        private final double monthlyRevenue;

        public RevenueStatsResponse(double todayRevenue, double monthlyRevenue) {
                this.todayRevenue = todayRevenue;
                this.monthlyRevenue = monthlyRevenue;
        }

        public double getTodayRevenue() {
                return todayRevenue;
        }

        public double getMonthlyRevenue() {
                return monthlyRevenue;
        }
}
