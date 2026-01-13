package com.coreerp.coreerp.report;

import com.coreerp.coreerp.common.security.CurrentUser;
import com.coreerp.coreerp.common.security.SecurityUser;
import java.util.List;
import com.coreerp.coreerp.report.dto.DashboardSummaryResponse;
import com.coreerp.coreerp.report.dto.LowStockResponse;
import com.coreerp.coreerp.report.dto.TopProductResponse;
import com.coreerp.coreerp.report.dto.RevenueStatsResponse;
import org.springframework.web.bind.annotation.*;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.coreerp.coreerp.report.dto.*;

@RestController
@RequestMapping("/api/report")
@PreAuthorize("hasAnyRole('COMPANY_ADMIN','SUPER_ADMIN','MEMBER')")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/dashboard")
    public DashboardSummaryResponse dashboard() {

        SecurityUser user = CurrentUser.get();
        if (user == null) {
            throw new RuntimeException("Unauthorized");
        }

        return reportService.dashboard(user.getCompanyId());
    }

    @GetMapping("/low-stock")
    public List<LowStockResponse> lowStock() {
        Long companyId = CurrentUser.get().getCompanyId();
        return reportService.lowStock(companyId);
    }

    @GetMapping("/top-products")
    public List<TopProductResponse> topProducts() {
        Long companyId = CurrentUser.get().getCompanyId();
        return reportService.topProducts(companyId);
    }

    @GetMapping("/revenue")
    public RevenueStatsResponse revenue() {
        Long companyId = CurrentUser.get().getCompanyId();
        return reportService.revenueStats(companyId);
    }
}
