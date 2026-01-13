// src/main/java/com/coreerp/coreerp/invoice/InvoiceService.java
package com.coreerp.coreerp.invoice;

import com.coreerp.coreerp.common.security.CurrentUser;
import com.coreerp.coreerp.company.CompanyEntity;
import com.coreerp.coreerp.company.CompanyRepository;
import com.coreerp.coreerp.customer.CustomerEntity;
import com.coreerp.coreerp.customer.CustomerRepository;
import com.coreerp.coreerp.invoice.dto.InvoiceCreateRequest;
import com.coreerp.coreerp.invoice.dto.InvoiceResponse;
import com.coreerp.coreerp.product.ProductEntity;
import com.coreerp.coreerp.product.ProductRepository;
import com.coreerp.coreerp.stock.StockMovementEntity;
import com.coreerp.coreerp.stock.StockMovementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.coreerp.coreerp.common.error.BadRequestException;

import java.time.Instant;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class InvoiceService {

        private final InvoiceRepository invoices;
        private final CustomerRepository customers;
        private final ProductRepository products;
        private final StockMovementRepository stockMovements;
        private final CompanyRepository companies;

        public InvoiceService(
                        InvoiceRepository invoices,
                        CustomerRepository customers,
                        ProductRepository products,
                        StockMovementRepository stockMovements,
                        CompanyRepository companies) {
                this.invoices = invoices;
                this.customers = customers;
                this.products = products;
                this.stockMovements = stockMovements;
                this.companies = companies;
        }

        @Transactional
        public InvoiceResponse create(InvoiceCreateRequest req) {
                Long companyId = CurrentUser.get().getCompanyId();

                CustomerEntity customer = customers.findByIdAndCompany_Id(req.getCustomerId(), companyId)
                                .orElseThrow(() -> new IllegalStateException("Customer not found"));

                CompanyEntity company = companies.findById(companyId)
                                .orElseThrow(() -> new IllegalStateException("Company not found"));

                InvoiceEntity invoice = new InvoiceEntity();
                invoice.setInvoiceNo("INV-" + UUID.randomUUID().toString().substring(0, 8));
                invoice.setCustomer(customer);
                invoice.setCompany(company);

                List<InvoiceItemEntity> items = req.getItems().stream().map(itemReq -> {
                        ProductEntity product = products.findByIdAndCompany_Id(itemReq.getProductId(), companyId)
                                        .orElseThrow(() -> new IllegalStateException("Product not found"));

                        if (product.getStock() < itemReq.getQuantity()) {
                                throw new BadRequestException(
                                                "Insufficient stock for product " + product.getName());
                        }

                        // 1️⃣ Stok azalt
                        product.setStock(product.getStock() - itemReq.getQuantity());
                        products.save(product); // << zorunlu, cascade yok

                        // 2️⃣ Stok hareketi oluştur
                        StockMovementEntity sm = new StockMovementEntity();
                        sm.setType(StockMovementEntity.Type.OUT);
                        sm.setQuantity(itemReq.getQuantity());
                        sm.setProduct(product);
                        sm.setCompany(company);
                        sm.setNote("Invoice " + invoice.getInvoiceNo()); // << ekstra güvenli
                        stockMovements.save(sm);

                        InvoiceItemEntity ii = new InvoiceItemEntity();
                        ii.setInvoice(invoice);
                        ii.setProduct(product);
                        ii.setQuantity(itemReq.getQuantity());
                        return ii;
                }).collect(Collectors.toList());

                invoice.setItems(items);
                InvoiceEntity saved = invoices.save(invoice);

                return new InvoiceResponse(
                                saved.getId(),
                                saved.getInvoiceNo(),
                                saved.getCreatedAt(),
                                customer.getId(),
                                items.stream()
                                                .map(i -> i.getProduct().getName() + " x" + i.getQuantity())
                                                .collect(Collectors.toList()));
        }

        public List<InvoiceResponse> list() {
                Long companyId = CurrentUser.get().getCompanyId();

                return invoices.findAllByCompany_IdOrderByCreatedAtDesc(companyId)
                                .stream()
                                .map(i -> new InvoiceResponse(
                                                i.getId(),
                                                i.getInvoiceNo(),
                                                i.getCreatedAt(),
                                                i.getCustomer().getId(),
                                                i.getItems().stream()
                                                                .map(it -> it.getProduct().getName() + " x"
                                                                                + it.getQuantity())
                                                                .collect(Collectors.toList())))
                                .collect(Collectors.toList());
        }
}
