package com.crm.controller;

import com.crm.service.CrmService;
import com.crm.service.ReportService;
import com.crm.entity.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reports")
public class ReportController {

    @Autowired private CrmService crmService;
    @Autowired private ReportService reportService;

    private void addCommon(Model model, UserDetails ud) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        model.addAttribute("currentUser", u);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(u != null ? u.getId() : 0L));
    }

    @GetMapping
    public String reports(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        return "report/index";
    }

    @GetMapping("/customers")
    public String customerReport(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("customers", crmService.getAllCustomers());
        return "report/customers";
    }

    @GetMapping("/leads")
    public String leadReport(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("leads", crmService.getAllLeads());
        return "report/leads";
    }

    @GetMapping("/sales")
    public String salesReport(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("orders", crmService.getAllOrders());
        model.addAttribute("payments", crmService.getAllPayments());
        return "report/sales";
    }

    @GetMapping("/performance")
    public String performanceReport(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("employees", crmService.getAllEmployees());
        return "report/performance";
    }

    // PDF Downloads
    @GetMapping("/pdf/customers")
    public ResponseEntity<byte[]> customerPdf() throws Exception {
        byte[] pdf = reportService.generateCustomerReportPdf();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=customers-report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/pdf/leads")
    public ResponseEntity<byte[]> leadPdf() throws Exception {
        byte[] pdf = reportService.generateLeadReportPdf();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=leads-report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/pdf/sales")
    public ResponseEntity<byte[]> salesPdf() throws Exception {
        byte[] pdf = reportService.generateSalesReportPdf();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sales-report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    @GetMapping("/pdf/performance")
    public ResponseEntity<byte[]> performancePdf() throws Exception {
        byte[] pdf = reportService.generatePerformanceReportPdf();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=performance-report.pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(pdf);
    }

    // Excel Downloads
    @GetMapping("/excel/customers")
    public ResponseEntity<byte[]> customerExcel() throws Exception {
        byte[] excel = reportService.generateCustomerReportExcel();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=customers-report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excel);
    }

    @GetMapping("/excel/leads")
    public ResponseEntity<byte[]> leadExcel() throws Exception {
        byte[] excel = reportService.generateLeadReportExcel();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=leads-report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excel);
    }

    @GetMapping("/excel/sales")
    public ResponseEntity<byte[]> salesExcel() throws Exception {
        byte[] excel = reportService.generateSalesReportExcel();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=sales-report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excel);
    }

    @GetMapping("/excel/performance")
    public ResponseEntity<byte[]> performanceExcel() throws Exception {
        byte[] excel = reportService.generatePerformanceReportExcel();
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=performance-report.xlsx")
                .contentType(MediaType.parseMediaType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"))
                .body(excel);
    }
}
