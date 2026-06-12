package com.crm.controller;

import com.crm.entity.*;
import com.crm.service.CrmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;
import java.util.UUID;

@Controller
public class GenericController {

    @Autowired
    private CrmService crmService;

    private void addCommon(Model model, UserDetails ud) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        model.addAttribute("currentUser", u);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(u != null ? u.getId() : 0L));
    }

    // ==================== OPPORTUNITIES ====================
    @GetMapping("/opportunities")
    public String opportunities(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("opportunities", crmService.getAllOpportunities());
        model.addAttribute("stages", List.of("PROSPECTING","QUALIFICATION","PROPOSAL","NEGOTIATION","CLOSED_WON","CLOSED_LOST"));
        return "opportunity/list";
    }

    @GetMapping("/opportunities/new")
    public String newOpportunity(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("opportunity", new Opportunity());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("stages", List.of("PROSPECTING","QUALIFICATION","PROPOSAL","NEGOTIATION","CLOSED_WON","CLOSED_LOST"));
        return "opportunity/form";
    }

    @PostMapping("/opportunities/save")
    public String saveOpportunity(@ModelAttribute Opportunity o, RedirectAttributes ra) {
        crmService.saveOpportunity(o);
        ra.addFlashAttribute("success", "Opportunity saved.");
        return "redirect:/opportunities";
    }

    @GetMapping("/opportunities/{id}/edit")
    public String editOpportunity(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("opportunity", crmService.getOpportunityById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("stages", List.of("PROSPECTING","QUALIFICATION","PROPOSAL","NEGOTIATION","CLOSED_WON","CLOSED_LOST"));
        return "opportunity/form";
    }

    @GetMapping("/opportunities/{id}/delete")
    public String deleteOpportunity(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteOpportunity(id);
        ra.addFlashAttribute("success", "Opportunity deleted.");
        return "redirect:/opportunities";
    }

    // ==================== CONTACTS ====================
    @GetMapping("/contacts")
    public String contacts(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("contacts", crmService.getAllContacts());
        return "contact/list";
    }

    @GetMapping("/contacts/new")
    public String newContact(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("contact", new Contact());
        model.addAttribute("customers", crmService.getAllCustomers());
        return "contact/form";
    }

    @PostMapping("/contacts/save")
    public String saveContact(@ModelAttribute Contact c, RedirectAttributes ra) {
        crmService.saveContact(c);
        ra.addFlashAttribute("success", "Contact saved.");
        return "redirect:/contacts";
    }

    @GetMapping("/contacts/{id}/edit")
    public String editContact(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("contact", crmService.getContactById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        return "contact/form";
    }

    @GetMapping("/contacts/{id}/delete")
    public String deleteContact(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteContact(id);
        ra.addFlashAttribute("success", "Contact deleted.");
        return "redirect:/contacts";
    }

    // ==================== INTERACTIONS ====================
    @GetMapping("/interactions")
    public String interactions(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("interactions", crmService.getAllInteractions());
        return "interaction/list";
    }

    @GetMapping("/interactions/new")
    public String newInteraction(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("interaction", new Interaction());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("types", List.of("CALL","EMAIL","MEETING","CHAT","VISIT"));
        return "interaction/form";
    }

    @PostMapping("/interactions/save")
    public String saveInteraction(@ModelAttribute Interaction i, RedirectAttributes ra) {
        crmService.saveInteraction(i);
        ra.addFlashAttribute("success", "Interaction logged.");
        return "redirect:/interactions";
    }

    @GetMapping("/interactions/{id}/delete")
    public String deleteInteraction(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteInteraction(id);
        ra.addFlashAttribute("success", "Interaction deleted.");
        return "redirect:/interactions";
    }

    // ==================== CALLS ====================
    @GetMapping("/calls")
    public String calls(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("calls", crmService.getAllCalls());
        return "call/list";
    }

    @GetMapping("/calls/new")
    public String newCall(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("call", new Call());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("directions", List.of("INBOUND","OUTBOUND"));
        model.addAttribute("statuses", List.of("SCHEDULED","COMPLETED","MISSED","CANCELLED"));
        return "call/form";
    }

    @PostMapping("/calls/save")
    public String saveCall(@ModelAttribute Call c, RedirectAttributes ra) {
        crmService.saveCall(c);
        ra.addFlashAttribute("success", "Call saved.");
        return "redirect:/calls";
    }

    @GetMapping("/calls/{id}/edit")
    public String editCall(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("call", crmService.getCallById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("directions", List.of("INBOUND","OUTBOUND"));
        model.addAttribute("statuses", List.of("SCHEDULED","COMPLETED","MISSED","CANCELLED"));
        return "call/form";
    }

    @GetMapping("/calls/{id}/delete")
    public String deleteCall(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteCall(id);
        ra.addFlashAttribute("success", "Call deleted.");
        return "redirect:/calls";
    }

    // ==================== MEETINGS ====================
    @GetMapping("/meetings")
    public String meetings(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("meetings", crmService.getAllMeetings());
        return "meeting/list";
    }

    @GetMapping("/meetings/new")
    public String newMeeting(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("meeting", new Meeting());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("types", List.of("IN_PERSON","VIDEO_CALL","PHONE"));
        model.addAttribute("statuses", List.of("SCHEDULED","COMPLETED","CANCELLED","POSTPONED"));
        return "meeting/form";
    }

    @PostMapping("/meetings/save")
    public String saveMeeting(@ModelAttribute Meeting m, RedirectAttributes ra) {
        crmService.saveMeeting(m);
        ra.addFlashAttribute("success", "Meeting saved.");
        return "redirect:/meetings";
    }

    @GetMapping("/meetings/{id}/edit")
    public String editMeeting(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("meeting", crmService.getMeetingById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("types", List.of("IN_PERSON","VIDEO_CALL","PHONE"));
        model.addAttribute("statuses", List.of("SCHEDULED","COMPLETED","CANCELLED","POSTPONED"));
        return "meeting/form";
    }

    @GetMapping("/meetings/{id}/delete")
    public String deleteMeeting(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteMeeting(id);
        ra.addFlashAttribute("success", "Meeting deleted.");
        return "redirect:/meetings";
    }

    // ==================== FOLLOWUPS ====================
    @GetMapping("/followups")
    public String followups(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("followups", crmService.getAllFollowups());
        model.addAttribute("statuses", List.of("PENDING","COMPLETED","OVERDUE","CANCELLED"));
        return "followup/list";
    }

    @GetMapping("/followups/new")
    public String newFollowup(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("followup", new Followup());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("leads", crmService.getAllLeads());
        model.addAttribute("types", List.of("CALL","EMAIL","MEETING","SMS"));
        model.addAttribute("statuses", List.of("PENDING","COMPLETED","OVERDUE","CANCELLED"));
        return "followup/form";
    }

    @PostMapping("/followups/save")
    public String saveFollowup(@ModelAttribute Followup f, RedirectAttributes ra) {
        crmService.saveFollowup(f);
        ra.addFlashAttribute("success", "Follow-up saved.");
        return "redirect:/followups";
    }

    @GetMapping("/followups/{id}/edit")
    public String editFollowup(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("followup", crmService.getFollowupById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("leads", crmService.getAllLeads());
        model.addAttribute("types", List.of("CALL","EMAIL","MEETING","SMS"));
        model.addAttribute("statuses", List.of("PENDING","COMPLETED","OVERDUE","CANCELLED"));
        return "followup/form";
    }

    @GetMapping("/followups/{id}/delete")
    public String deleteFollowup(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteFollowup(id);
        ra.addFlashAttribute("success", "Follow-up deleted.");
        return "redirect:/followups";
    }

    @GetMapping("/followups/{id}/complete")
    public String completeFollowup(@PathVariable Long id, RedirectAttributes ra) {
        Followup f = crmService.getFollowupById(id).orElseThrow();
        f.setStatus("COMPLETED");
        f.setCompletedAt(java.time.LocalDateTime.now());
        crmService.saveFollowup(f);
        ra.addFlashAttribute("success", "Follow-up marked complete.");
        return "redirect:/followups";
    }

    // ==================== INQUIRIES ====================
    @GetMapping("/inquiries")
    public String inquiries(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("inquiries", crmService.getAllInquiries());
        return "inquiry/list";
    }

    @GetMapping("/inquiries/new")
    public String newInquiry(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("inquiry", new Inquiry());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("categories", List.of("PRODUCT","SERVICE","PRICING","TECHNICAL","GENERAL"));
        return "inquiry/form";
    }

    @PostMapping("/inquiries/save")
    public String saveInquiry(@ModelAttribute Inquiry i, RedirectAttributes ra) {
        crmService.saveInquiry(i);
        ra.addFlashAttribute("success", "Inquiry saved.");
        return "redirect:/inquiries";
    }

    @GetMapping("/inquiries/{id}/edit")
    public String editInquiry(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("inquiry", crmService.getInquiryById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("categories", List.of("PRODUCT","SERVICE","PRICING","TECHNICAL","GENERAL"));
        model.addAttribute("statuses", List.of("OPEN","IN_PROGRESS","RESOLVED","CLOSED"));
        return "inquiry/form";
    }

    @GetMapping("/inquiries/{id}/delete")
    public String deleteInquiry(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteInquiry(id);
        ra.addFlashAttribute("success", "Inquiry deleted.");
        return "redirect:/inquiries";
    }

    // ==================== COMPLAINTS ====================
    @GetMapping("/complaints")
    public String complaints(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("complaints", crmService.getAllComplaints());
        return "complaint/list";
    }

    @GetMapping("/complaints/new")
    public String newComplaint(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("complaint", new Complaint());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("categories", List.of("PRODUCT","SERVICE","BILLING","SUPPORT","DELIVERY"));
        model.addAttribute("severities", List.of("LOW","MEDIUM","HIGH","CRITICAL"));
        return "complaint/form";
    }

    @PostMapping("/complaints/save")
    public String saveComplaint(@ModelAttribute Complaint c, RedirectAttributes ra) {
        crmService.saveComplaint(c);
        ra.addFlashAttribute("success", "Complaint saved.");
        return "redirect:/complaints";
    }

    @GetMapping("/complaints/{id}/edit")
    public String editComplaint(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("complaint", crmService.getComplaintById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("categories", List.of("PRODUCT","SERVICE","BILLING","SUPPORT","DELIVERY"));
        model.addAttribute("severities", List.of("LOW","MEDIUM","HIGH","CRITICAL"));
        model.addAttribute("statuses", List.of("OPEN","ASSIGNED","IN_PROGRESS","RESOLVED","CLOSED"));
        return "complaint/form";
    }

    @GetMapping("/complaints/{id}/delete")
    public String deleteComplaint(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteComplaint(id);
        ra.addFlashAttribute("success", "Complaint deleted.");
        return "redirect:/complaints";
    }

    // ==================== TICKETS ====================
    @GetMapping("/tickets")
    public String tickets(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("tickets", crmService.getAllTickets());
        return "ticket/list";
    }

    @GetMapping("/tickets/new")
    public String newTicket(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("ticket", new Ticket());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("types", List.of("TECHNICAL","BILLING","GENERAL","BUG"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH","URGENT"));
        return "ticket/form";
    }

    @PostMapping("/tickets/save")
    public String saveTicket(@ModelAttribute Ticket t, RedirectAttributes ra) {
        crmService.saveTicket(t);
        ra.addFlashAttribute("success", "Ticket saved.");
        return "redirect:/tickets";
    }

    @GetMapping("/tickets/{id}/edit")
    public String editTicket(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("ticket", crmService.getTicketById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("types", List.of("TECHNICAL","BILLING","GENERAL","BUG"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH","URGENT"));
        model.addAttribute("statuses", List.of("OPEN","IN_PROGRESS","PENDING","RESOLVED","CLOSED"));
        return "ticket/form";
    }

    @GetMapping("/tickets/{id}/delete")
    public String deleteTicket(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteTicket(id);
        ra.addFlashAttribute("success", "Ticket deleted.");
        return "redirect:/tickets";
    }

    // ==================== FEEDBACK ====================
    @GetMapping("/feedback")
    public String feedback(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("feedbacks", crmService.getAllFeedbacks());
        return "feedback/list";
    }

    @GetMapping("/feedback/new")
    public String newFeedback(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("feedback", new Feedback());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("categories", List.of("PRODUCT","SERVICE","SUPPORT","OVERALL"));
        return "feedback/form";
    }

    @PostMapping("/feedback/save")
    public String saveFeedback(@ModelAttribute Feedback f, RedirectAttributes ra) {
        crmService.saveFeedback(f);
        ra.addFlashAttribute("success", "Feedback saved.");
        return "redirect:/feedback";
    }

    @GetMapping("/feedback/{id}/delete")
    public String deleteFeedback(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteFeedback(id);
        ra.addFlashAttribute("success", "Feedback deleted.");
        return "redirect:/feedback";
    }

    // ==================== SURVEYS ====================
    @GetMapping("/surveys")
    public String surveys(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("surveys", crmService.getAllSurveys());
        return "survey/list";
    }

    @GetMapping("/surveys/new")
    public String newSurvey(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("survey", new Survey());
        model.addAttribute("statuses", List.of("DRAFT","ACTIVE","CLOSED"));
        return "survey/form";
    }

    @PostMapping("/surveys/save")
    public String saveSurvey(@ModelAttribute Survey s, RedirectAttributes ra) {
        crmService.saveSurvey(s);
        ra.addFlashAttribute("success", "Survey saved.");
        return "redirect:/surveys";
    }

    @GetMapping("/surveys/{id}/edit")
    public String editSurvey(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("survey", crmService.getSurveyById(id).orElseThrow());
        model.addAttribute("statuses", List.of("DRAFT","ACTIVE","CLOSED"));
        return "survey/form";
    }

    @GetMapping("/surveys/{id}/delete")
    public String deleteSurvey(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteSurvey(id);
        ra.addFlashAttribute("success", "Survey deleted.");
        return "redirect:/surveys";
    }

    // ==================== PRODUCTS ====================
    @GetMapping("/products")
    public String products(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("products", crmService.getAllProducts());
        return "product/list";
    }

    @GetMapping("/products/new")
    public String newProduct(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("product", new Product());
        model.addAttribute("units", List.of("PCS","KG","LTR","MTR","BOX","SET"));
        return "product/form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute Product p, RedirectAttributes ra) {
        crmService.saveProduct(p);
        ra.addFlashAttribute("success", "Product saved.");
        return "redirect:/products";
    }

    @GetMapping("/products/{id}/edit")
    public String editProduct(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("product", crmService.getProductById(id).orElseThrow());
        model.addAttribute("units", List.of("PCS","KG","LTR","MTR","BOX","SET"));
        return "product/form";
    }

    @GetMapping("/products/{id}/delete")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteProduct(id);
        ra.addFlashAttribute("success", "Product deleted.");
        return "redirect:/products";
    }

    // ==================== SERVICES ====================
    @GetMapping("/services")
    public String services(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("services", crmService.getAllServices());
        return "service/list";
    }

    @GetMapping("/services/new")
    public String newService(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("service", new ServiceEntity());
        model.addAttribute("categories", List.of("Professional Services","Training","Maintenance","Consulting","Support"));
        return "service/form";
    }

    @PostMapping("/services/save")
    public String saveService(@ModelAttribute ServiceEntity s, RedirectAttributes ra) {
        crmService.saveService(s);
        ra.addFlashAttribute("success", "Service saved.");
        return "redirect:/services";
    }

    @GetMapping("/services/{id}/edit")
    public String editService(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("service", crmService.getServiceById(id).orElseThrow());
        model.addAttribute("categories", List.of("Professional Services","Training","Maintenance","Consulting","Support"));
        return "service/form";
    }

    @GetMapping("/services/{id}/delete")
    public String deleteService(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteService(id);
        ra.addFlashAttribute("success", "Service deleted.");
        return "redirect:/services";
    }

    // ==================== QUOTATIONS ====================
    @GetMapping("/quotations")
    public String quotations(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("quotations", crmService.getAllQuotations());
        return "quotation/list";
    }

    @GetMapping("/quotations/new")
    public String newQuotation(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("quotation", new Quotation());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("products", crmService.getActiveProducts());
        model.addAttribute("services", crmService.getActiveServices());
        model.addAttribute("statuses", List.of("DRAFT","SENT","ACCEPTED","REJECTED","EXPIRED"));
        return "quotation/form";
    }

    @PostMapping("/quotations/save")
    public String saveQuotation(@ModelAttribute Quotation q, RedirectAttributes ra) {
        crmService.saveQuotation(q);
        ra.addFlashAttribute("success", "Quotation saved.");
        return "redirect:/quotations";
    }

    @GetMapping("/quotations/{id}/edit")
    public String editQuotation(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("quotation", crmService.getQuotationById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("statuses", List.of("DRAFT","SENT","ACCEPTED","REJECTED","EXPIRED"));
        return "quotation/form";
    }

    @GetMapping("/quotations/{id}/delete")
    public String deleteQuotation(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteQuotation(id);
        ra.addFlashAttribute("success", "Quotation deleted.");
        return "redirect:/quotations";
    }

    // ==================== ORDERS ====================
    @GetMapping("/orders")
    public String orders(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("orders", crmService.getAllOrders());
        model.addAttribute("statuses", List.of("PENDING","CONFIRMED","PROCESSING","SHIPPED","DELIVERED","CANCELLED"));
        return "order/list";
    }

    @GetMapping("/orders/new")
    public String newOrder(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("order", new Order());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("statuses", List.of("PENDING","CONFIRMED","PROCESSING","SHIPPED","DELIVERED","CANCELLED"));
        return "order/form";
    }

    @PostMapping("/orders/save")
    public String saveOrder(@ModelAttribute Order o, RedirectAttributes ra) {
        crmService.saveOrder(o);
        ra.addFlashAttribute("success", "Order saved.");
        return "redirect:/orders";
    }

    @GetMapping("/orders/{id}/edit")
    public String editOrder(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("order", crmService.getOrderById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("statuses", List.of("PENDING","CONFIRMED","PROCESSING","SHIPPED","DELIVERED","CANCELLED"));
        return "order/form";
    }

    @GetMapping("/orders/{id}/delete")
    public String deleteOrder(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteOrder(id);
        ra.addFlashAttribute("success", "Order deleted.");
        return "redirect:/orders";
    }

    // ==================== INVOICES ====================
    @GetMapping("/invoices")
    public String invoices(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("invoices", crmService.getAllInvoices());
        return "invoice/list";
    }

    @GetMapping("/invoices/new")
    public String newInvoice(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("invoice", new Invoice());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("orders", crmService.getAllOrders());
        model.addAttribute("statuses", List.of("DRAFT","SENT","PAID","OVERDUE","CANCELLED"));
        return "invoice/form";
    }

    @PostMapping("/invoices/save")
    public String saveInvoice(@ModelAttribute Invoice i, RedirectAttributes ra) {
        crmService.saveInvoice(i);
        ra.addFlashAttribute("success", "Invoice saved.");
        return "redirect:/invoices";
    }

    @GetMapping("/invoices/{id}/edit")
    public String editInvoice(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("invoice", crmService.getInvoiceById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("orders", crmService.getAllOrders());
        model.addAttribute("statuses", List.of("DRAFT","SENT","PAID","OVERDUE","CANCELLED"));
        return "invoice/form";
    }

    @GetMapping("/invoices/{id}/delete")
    public String deleteInvoice(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteInvoice(id);
        ra.addFlashAttribute("success", "Invoice deleted.");
        return "redirect:/invoices";
    }

    // ==================== PAYMENTS ====================
    @GetMapping("/payments")
    public String payments(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("payments", crmService.getAllPayments());
        return "payment/list";
    }

    @GetMapping("/payments/new")
    public String newPayment(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("payment", new Payment());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("invoices", crmService.getAllInvoices());
        model.addAttribute("methods", List.of("CASH","CHEQUE","BANK_TRANSFER","UPI","CARD","ONLINE"));
        model.addAttribute("statuses", List.of("PENDING","COMPLETED","FAILED","REFUNDED"));
        return "payment/form";
    }

    @PostMapping("/payments/save")
    public String savePayment(@ModelAttribute Payment p, RedirectAttributes ra) {
        crmService.savePayment(p);
        ra.addFlashAttribute("success", "Payment saved.");
        return "redirect:/payments";
    }

    @GetMapping("/payments/{id}/edit")
    public String editPayment(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("payment", crmService.getPaymentById(id).orElseThrow());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("invoices", crmService.getAllInvoices());
        model.addAttribute("methods", List.of("CASH","CHEQUE","BANK_TRANSFER","UPI","CARD","ONLINE"));
        model.addAttribute("statuses", List.of("PENDING","COMPLETED","FAILED","REFUNDED"));
        return "payment/form";
    }

    @GetMapping("/payments/{id}/delete")
    public String deletePayment(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deletePayment(id);
        ra.addFlashAttribute("success", "Payment deleted.");
        return "redirect:/payments";
    }

    // ==================== DOCUMENTS ====================
    @GetMapping("/documents")
    public String documents(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("documents", crmService.getAllDocuments());
        return "document/list";
    }

    @GetMapping("/documents/upload")
    public String uploadForm(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("document", new Document());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("categories", List.of("CONTRACT","PROPOSAL","INVOICE","REPORT","OTHER"));
        return "document/form";
    }

    @PostMapping("/documents/upload")
    public String upload(@ModelAttribute Document document,
                         @RequestParam("file") MultipartFile file,
                         @AuthenticationPrincipal UserDetails ud,
                         RedirectAttributes ra) throws IOException {
        if (!file.isEmpty()) {
            String uploadDir = "uploads/documents/";
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) Files.createDirectories(uploadPath);
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Files.copy(file.getInputStream(), uploadPath.resolve(fileName), StandardCopyOption.REPLACE_EXISTING);
            document.setFileName(file.getOriginalFilename());
            document.setFilePath(uploadDir + fileName);
            document.setFileSize(file.getSize());
            document.setFileType(file.getContentType());
        }
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        if (u != null) {
            crmService.getEmployeeByUserId(u.getId()).ifPresent(document::setUploadedBy);
        }
        crmService.saveDocument(document);
        ra.addFlashAttribute("success", "Document uploaded.");
        return "redirect:/documents";
    }

    @GetMapping("/documents/{id}/delete")
    public String deleteDocument(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteDocument(id);
        ra.addFlashAttribute("success", "Document deleted.");
        return "redirect:/documents";
    }

    // ==================== TASKS ====================
    @GetMapping("/tasks")
    public String tasks(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("tasks", crmService.getAllTasks());
        model.addAttribute("statuses", List.of("PENDING","IN_PROGRESS","COMPLETED","CANCELLED"));
        return "task/list";
    }

    @GetMapping("/tasks/new")
    public String newTask(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("task", new Task());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("types", List.of("CALL","EMAIL","MEETING","FOLLOW_UP","OTHER"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH","URGENT"));
        model.addAttribute("statuses", List.of("PENDING","IN_PROGRESS","COMPLETED","CANCELLED"));
        return "task/form";
    }

    @PostMapping("/tasks/save")
    public String saveTask(@ModelAttribute Task t, RedirectAttributes ra) {
        crmService.saveTask(t);
        ra.addFlashAttribute("success", "Task saved.");
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/{id}/edit")
    public String editTask(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("task", crmService.getTaskById(id).orElseThrow());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("customers", crmService.getAllCustomers());
        model.addAttribute("types", List.of("CALL","EMAIL","MEETING","FOLLOW_UP","OTHER"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH","URGENT"));
        model.addAttribute("statuses", List.of("PENDING","IN_PROGRESS","COMPLETED","CANCELLED"));
        return "task/form";
    }

    @GetMapping("/tasks/{id}/delete")
    public String deleteTask(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteTask(id);
        ra.addFlashAttribute("success", "Task deleted.");
        return "redirect:/tasks";
    }

    @GetMapping("/tasks/{id}/complete")
    public String completeTask(@PathVariable Long id, RedirectAttributes ra) {
        Task t = crmService.getTaskById(id).orElseThrow();
        t.setStatus("COMPLETED");
        t.setCompletedAt(java.time.LocalDateTime.now());
        crmService.saveTask(t);
        ra.addFlashAttribute("success", "Task completed.");
        return "redirect:/tasks";
    }

    // ==================== NOTIFICATIONS ====================
    @GetMapping("/notifications")
    public String notifications(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        if (u != null) {
            model.addAttribute("notifications", crmService.getUnreadNotifications(u.getId()));
        }
        return "notification/list";
    }

    @GetMapping("/notifications/mark-read")
    public String markAllRead(@AuthenticationPrincipal UserDetails ud, RedirectAttributes ra) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        if (u != null) crmService.markAllNotificationsRead(u.getId());
        ra.addFlashAttribute("success", "All notifications marked as read.");
        return "redirect:/notifications";
    }
}
