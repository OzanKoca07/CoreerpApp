// src/main/java/com/coreerp/coreerp/report/ReportService.java
package com.coreerp.coreerp.report;

import com.coreerp.coreerp.customer.CustomerRepository;
import com.coreerp.coreerp.invoice.InvoiceRepository;
import com.coreerp.coreerp.product.ProductRepository;
import com.coreerp.coreerp.stock.StockMovementRepository;
import com.coreerp.coreerp.report.dto.DashboardSummaryResponse;
import com.coreerp.coreerp.report.dto.LowStockResponse;
import com.coreerp.coreerp.report.dto.TopProductResponse;
import com.coreerp.coreerp.report.dto.RevenueStatsResponse;

import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;

@Service
public class ReportService {

        private final CustomerRepository customerRepository;
        private final ProductRepository productRepository;
        private final InvoiceRepository invoiceRepository;
        private final StockMovementRepository stockMovementRepository;

        public ReportService(
                        CustomerRepository customerRepository,
                        ProductRepository productRepository,
                        InvoiceRepository invoiceRepository,
                        StockMovementRepository stockMovementRepository) {

                this.customerRepository = customerRepository;
                this.productRepository = productRepository;
                this.invoiceRepository = invoiceRepository;
                this.stockMovementRepository = stockMovementRepository;
        }

        /** DASHBOARD STATISTICS */
        public DashboardSummaryResponse dashboard(Long companyId) {

                long customerCount = customerRepository.countByCompanyId(companyId);
                long productCount = productRepository.countByCompany_Id(companyId);

                Long stockSum = productRepository.sumStockByCompanyId(companyId);
                long totalStock = stockSum != null ? stockSum : 0L;

                long invoiceCount = invoiceRepository.countByCompany_Id(companyId);

                Double revenueSum = invoiceRepository.sumTotalAmountByCompanyId(companyId);
                double totalRevenue = revenueSum != null ? revenueSum : 0.0;

                long movementCount = stockMovementRepository.countByCompanyId(companyId);

                return new DashboardSummaryResponse(
                                customerCount,
                                productCount,
                                totalStock,
                                invoiceCount,
                                totalRevenue,
                                movementCount);
        }

        /** LOW STOCK LIST */
        public List<LowStockResponse> lowStock(Long companyId) {
                return productRepository.findAllByCompany_Id(companyId).stream()
                                .filter(p -> p.getStock() <= p.getLowStockThreshold())
                                .map(p -> new LowStockResponse(
                                                p.getId(),
                                                p.getName(),
                                                p.getStock(),
                                                p.getLowStockThreshold()))
                                .toList();
        }

        /** TOP SOLD PRODUCTS */
        public List<TopProductResponse> topProducts(Long companyId) {
                return stockMovementRepository.sumSoldByProduct(companyId).stream()
                                .map(arr -> new TopProductResponse(
                                                ((Number) arr[0]).longValue(),
                                                arr[1].toString(),
                                                ((Number) arr[2]).longValue()))
                                .toList();
        }

        /** TODAY & MONTHLY REVENUE */
        public RevenueStatsResponse revenueStats(Long companyId) {
                Instant now = Instant.now();

                Double todayRevenue = invoiceRepository.revenueFromDate(
                                companyId,
                                now.minus(1, ChronoUnit.DAYS));

                Double monthlyRevenue = invoiceRepository.revenueFromDate(
                                companyId,
                                now.minus(30, ChronoUnit.DAYS));

                return new RevenueStatsResponse(
                                todayRevenue != null ? todayRevenue : 0.0,
                                monthlyRevenue != null ? monthlyRevenue : 0.0);
        }
}
