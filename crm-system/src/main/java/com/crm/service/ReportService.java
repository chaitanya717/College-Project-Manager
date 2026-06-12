package com.crm.service;

import com.crm.entity.*;
import com.crm.repository.*;
import com.lowagie.text.*;
import com.lowagie.text.Font;
import com.lowagie.text.pdf.*;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.Color;
import java.io.ByteArrayOutputStream;
import java.util.List;

@Service
public class ReportService {

    @Autowired private CustomerRepository customerRepo;
    @Autowired private LeadRepository leadRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private PaymentRepository paymentRepo;
    @Autowired private EmployeeRepository empRepo;

    // ==================== PDF REPORTS ====================

    public byte[] generateCustomerReportPdf() throws Exception {
        List<Customer> customers = customerRepo.findAll();
        Document doc = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD, Color.DARK_GRAY);
        Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
        Font cellFont = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.BLACK);

        doc.add(new Paragraph("CRM System - Customer Report", titleFont));
        doc.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        table.setWidths(new float[]{1f, 3f, 3f, 2f, 2f, 2f});

        addPdfHeader(table, headerFont, "ID", "Name", "Email", "Segment", "Company", "Country");

        for (Customer c : customers) {
            addPdfCell(table, cellFont, String.valueOf(c.getId()));
            addPdfCell(table, cellFont, c.getUser() != null ? c.getUser().getName() : "");
            addPdfCell(table, cellFont, c.getUser() != null ? c.getUser().getEmail() : "");
            addPdfCell(table, cellFont, c.getSegment() != null ? c.getSegment() : "");
            addPdfCell(table, cellFont, c.getCompanyName() != null ? c.getCompanyName() : "");
            addPdfCell(table, cellFont, c.getCountry() != null ? c.getCountry() : "");
        }

        doc.add(table);
        doc.close();
        return out.toByteArray();
    }

    public byte[] generateLeadReportPdf() throws Exception {
        List<Lead> leads = leadRepo.findAll();
        Document doc = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD, Color.DARK_GRAY);
        Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
        Font cellFont = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.BLACK);

        doc.add(new Paragraph("CRM System - Lead Report", titleFont));
        doc.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(7);
        table.setWidthPercentage(100);
        addPdfHeader(table, headerFont, "ID", "Name", "Email", "Company", "Status", "Priority", "Source");

        for (Lead l : leads) {
            addPdfCell(table, cellFont, String.valueOf(l.getId()));
            addPdfCell(table, cellFont, l.getName());
            addPdfCell(table, cellFont, l.getEmail());
            addPdfCell(table, cellFont, l.getCompany() != null ? l.getCompany() : "");
            addPdfCell(table, cellFont, l.getStatus());
            addPdfCell(table, cellFont, l.getPriority());
            addPdfCell(table, cellFont, l.getSource() != null ? l.getSource() : "");
        }

        doc.add(table);
        doc.close();
        return out.toByteArray();
    }

    public byte[] generateSalesReportPdf() throws Exception {
        List<Order> orders = orderRepo.findAll();
        Document doc = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD, Color.DARK_GRAY);
        Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
        Font cellFont = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.BLACK);

        doc.add(new Paragraph("CRM System - Sales Report", titleFont));
        doc.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        addPdfHeader(table, headerFont, "Order#", "Customer", "Status", "Total", "Date", "Delivery");

        double grandTotal = 0;
        for (Order o : orders) {
            addPdfCell(table, cellFont, o.getOrderNumber());
            addPdfCell(table, cellFont, o.getCustomer() != null && o.getCustomer().getUser() != null ? o.getCustomer().getUser().getName() : "");
            addPdfCell(table, cellFont, o.getStatus());
            addPdfCell(table, cellFont, "₹" + String.format("%.2f", o.getTotalAmount()));
            addPdfCell(table, cellFont, o.getOrderDate() != null ? o.getOrderDate().toLocalDate().toString() : "");
            addPdfCell(table, cellFont, o.getDeliveryDate() != null ? o.getDeliveryDate().toString() : "");
            if (o.getTotalAmount() != null) grandTotal += o.getTotalAmount();
        }

        doc.add(table);
        doc.add(new Paragraph(" "));
        doc.add(new Paragraph("Grand Total: ₹" + String.format("%.2f", grandTotal), titleFont));
        doc.close();
        return out.toByteArray();
    }

    public byte[] generatePerformanceReportPdf() throws Exception {
        List<Employee> employees = empRepo.findAll();
        Document doc = new Document(PageSize.A4.rotate());
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter.getInstance(doc, out);
        doc.open();

        Font titleFont = new Font(Font.HELVETICA, 16, Font.BOLD, Color.DARK_GRAY);
        Font headerFont = new Font(Font.HELVETICA, 10, Font.BOLD, Color.WHITE);
        Font cellFont = new Font(Font.HELVETICA, 9, Font.NORMAL, Color.BLACK);

        doc.add(new Paragraph("CRM System - Employee Performance Report", titleFont));
        doc.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(6);
        table.setWidthPercentage(100);
        addPdfHeader(table, headerFont, "Code", "Name", "Department", "Leads Assigned", "Leads Converted", "Rating");

        for (Employee e : employees) {
            addPdfCell(table, cellFont, e.getEmployeeCode() != null ? e.getEmployeeCode() : "");
            addPdfCell(table, cellFont, e.getUser() != null ? e.getUser().getName() : "");
            addPdfCell(table, cellFont, e.getDepartment() != null ? e.getDepartment() : "");
            addPdfCell(table, cellFont, String.valueOf(e.getTotalLeadsAssigned()));
            addPdfCell(table, cellFont, String.valueOf(e.getTotalLeadsConverted()));
            addPdfCell(table, cellFont, e.getPerformanceRating() != null ? String.format("%.1f", e.getPerformanceRating()) : "N/A");
        }

        doc.add(table);
        doc.close();
        return out.toByteArray();
    }

    private void addPdfHeader(PdfPTable table, Font font, String... headers) {
        for (String h : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(h, font));
            cell.setBackgroundColor(new Color(52, 73, 94));
            cell.setPadding(5);
            table.addCell(cell);
        }
    }

    private void addPdfCell(PdfPTable table, Font font, String text) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setPadding(4);
        table.addCell(cell);
    }

    // ==================== EXCEL REPORTS ====================

    public byte[] generateCustomerReportExcel() throws Exception {
        List<Customer> customers = customerRepo.findAll();
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Customers");

        CellStyle headerStyle = createHeaderStyle(wb);
        Row header = sheet.createRow(0);
        String[] cols = {"ID", "Name", "Email", "Phone", "Segment", "Company", "Industry", "City", "Country", "Active"};
        for (int i = 0; i < cols.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(cols[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Customer c : customers) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(c.getId());
            row.createCell(1).setCellValue(c.getUser() != null ? c.getUser().getName() : "");
            row.createCell(2).setCellValue(c.getUser() != null ? c.getUser().getEmail() : "");
            row.createCell(3).setCellValue(c.getUser() != null ? c.getUser().getPhone() != null ? c.getUser().getPhone() : "" : "");
            row.createCell(4).setCellValue(c.getSegment() != null ? c.getSegment() : "");
            row.createCell(5).setCellValue(c.getCompanyName() != null ? c.getCompanyName() : "");
            row.createCell(6).setCellValue(c.getIndustry() != null ? c.getIndustry() : "");
            row.createCell(7).setCellValue(c.getCity() != null ? c.getCity() : "");
            row.createCell(8).setCellValue(c.getCountry() != null ? c.getCountry() : "");
            row.createCell(9).setCellValue(c.isActive() ? "Yes" : "No");
        }

        for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        wb.write(out);
        wb.close();
        return out.toByteArray();
    }

    public byte[] generateLeadReportExcel() throws Exception {
        List<Lead> leads = leadRepo.findAll();
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Leads");

        CellStyle headerStyle = createHeaderStyle(wb);
        Row header = sheet.createRow(0);
        String[] cols = {"ID", "Name", "Email", "Phone", "Company", "Source", "Status", "Priority", "Value", "Assigned To"};
        for (int i = 0; i < cols.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(cols[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Lead l : leads) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(l.getId());
            row.createCell(1).setCellValue(l.getName());
            row.createCell(2).setCellValue(l.getEmail());
            row.createCell(3).setCellValue(l.getPhone() != null ? l.getPhone() : "");
            row.createCell(4).setCellValue(l.getCompany() != null ? l.getCompany() : "");
            row.createCell(5).setCellValue(l.getSource() != null ? l.getSource() : "");
            row.createCell(6).setCellValue(l.getStatus());
            row.createCell(7).setCellValue(l.getPriority());
            row.createCell(8).setCellValue(l.getLeadValue() != null ? l.getLeadValue() : 0);
            row.createCell(9).setCellValue(l.getAssignedTo() != null && l.getAssignedTo().getUser() != null ? l.getAssignedTo().getUser().getName() : "Unassigned");
        }

        for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        wb.write(out);
        wb.close();
        return out.toByteArray();
    }

    public byte[] generateSalesReportExcel() throws Exception {
        List<Order> orders = orderRepo.findAll();
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Sales Orders");

        CellStyle headerStyle = createHeaderStyle(wb);
        Row header = sheet.createRow(0);
        String[] cols = {"Order#", "Customer", "Status", "Subtotal", "Tax", "Total", "Order Date", "Delivery Date"};
        for (int i = 0; i < cols.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(cols[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Order o : orders) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(o.getOrderNumber());
            row.createCell(1).setCellValue(o.getCustomer() != null && o.getCustomer().getUser() != null ? o.getCustomer().getUser().getName() : "");
            row.createCell(2).setCellValue(o.getStatus());
            row.createCell(3).setCellValue(o.getSubtotal() != null ? o.getSubtotal() : 0);
            row.createCell(4).setCellValue(o.getTaxAmount() != null ? o.getTaxAmount() : 0);
            row.createCell(5).setCellValue(o.getTotalAmount() != null ? o.getTotalAmount() : 0);
            row.createCell(6).setCellValue(o.getOrderDate() != null ? o.getOrderDate().toString() : "");
            row.createCell(7).setCellValue(o.getDeliveryDate() != null ? o.getDeliveryDate().toString() : "");
        }

        for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        wb.write(out);
        wb.close();
        return out.toByteArray();
    }

    public byte[] generatePerformanceReportExcel() throws Exception {
        List<Employee> employees = empRepo.findAll();
        Workbook wb = new XSSFWorkbook();
        Sheet sheet = wb.createSheet("Performance");

        CellStyle headerStyle = createHeaderStyle(wb);
        Row header = sheet.createRow(0);
        String[] cols = {"Code", "Name", "Department", "Designation", "Leads Assigned", "Leads Converted", "Conversion Rate", "Rating"};
        for (int i = 0; i < cols.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(cols[i]);
            cell.setCellStyle(headerStyle);
        }

        int rowNum = 1;
        for (Employee e : employees) {
            Row row = sheet.createRow(rowNum++);
            row.createCell(0).setCellValue(e.getEmployeeCode() != null ? e.getEmployeeCode() : "");
            row.createCell(1).setCellValue(e.getUser() != null ? e.getUser().getName() : "");
            row.createCell(2).setCellValue(e.getDepartment() != null ? e.getDepartment() : "");
            row.createCell(3).setCellValue(e.getDesignation() != null ? e.getDesignation() : "");
            row.createCell(4).setCellValue(e.getTotalLeadsAssigned());
            row.createCell(5).setCellValue(e.getTotalLeadsConverted());
            double rate = e.getTotalLeadsAssigned() > 0 ? (e.getTotalLeadsConverted() * 100.0 / e.getTotalLeadsAssigned()) : 0;
            row.createCell(6).setCellValue(String.format("%.1f%%", rate));
            row.createCell(7).setCellValue(e.getPerformanceRating() != null ? e.getPerformanceRating() : 0);
        }

        for (int i = 0; i < cols.length; i++) sheet.autoSizeColumn(i);

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        wb.write(out);
        wb.close();
        return out.toByteArray();
    }

    private CellStyle createHeaderStyle(Workbook wb) {
        CellStyle style = wb.createCellStyle();
        org.apache.poi.ss.usermodel.Font font = wb.createFont();
        font.setBold(true);
        font.setColor(IndexedColors.WHITE.getIndex());
        style.setFont(font);
        style.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
        style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
        style.setBorderBottom(BorderStyle.THIN);
        return style;
    }
}
