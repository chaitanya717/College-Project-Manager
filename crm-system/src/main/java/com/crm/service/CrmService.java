package com.crm.service;

import com.crm.entity.*;
import com.crm.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class CrmService {

    @Autowired private UserRepository userRepo;
    @Autowired private EmployeeRepository empRepo;
    @Autowired private CustomerRepository custRepo;
    @Autowired private LeadRepository leadRepo;
    @Autowired private OpportunityRepository oppRepo;
    @Autowired private ContactRepository contactRepo;
    @Autowired private InteractionRepository interactionRepo;
    @Autowired private CallRepository callRepo;
    @Autowired private MeetingRepository meetingRepo;
    @Autowired private FollowupRepository followupRepo;
    @Autowired private InquiryRepository inquiryRepo;
    @Autowired private ComplaintRepository complaintRepo;
    @Autowired private TicketRepository ticketRepo;
    @Autowired private FeedbackRepository feedbackRepo;
    @Autowired private SurveyRepository surveyRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private ServiceEntityRepository serviceRepo;
    @Autowired private QuotationRepository quotationRepo;
    @Autowired private OrderRepository orderRepo;
    @Autowired private InvoiceRepository invoiceRepo;
    @Autowired private PaymentRepository paymentRepo;
    @Autowired private DocumentRepository docRepo;
    @Autowired private TaskRepository taskRepo;
    @Autowired private NotificationRepository notifRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    // ==================== USER ====================
    public List<User> getAllUsers() { return userRepo.findAll(); }
    public Optional<User> getUserById(Long id) { return userRepo.findById(id); }
    public Optional<User> getUserByEmail(String email) { return userRepo.findByEmail(email); }

    public User saveUser(User user) {
        if (user.getId() == null) {
            user.setPassword(passwordEncoder.encode(user.getPassword()));
        }
        return userRepo.save(user);
    }

    public void changePassword(Long userId, String newPassword) {
        userRepo.findById(userId).ifPresent(u -> {
            u.setPassword(passwordEncoder.encode(newPassword));
            userRepo.save(u);
        });
    }

    public boolean verifyPassword(Long userId, String rawPassword) {
        return userRepo.findById(userId)
                .map(u -> passwordEncoder.matches(rawPassword, u.getPassword()))
                .orElse(false);
    }

    public void toggleUserStatus(Long id) {
        userRepo.findById(id).ifPresent(u -> {
            u.setActive(!u.isActive());
            userRepo.save(u);
        });
    }

    public void deleteUser(Long id) { userRepo.deleteById(id); }

    // ==================== EMPLOYEE ====================
    public List<Employee> getAllEmployees() { return empRepo.findAll(); }
    public Optional<Employee> getEmployeeById(Long id) { return empRepo.findById(id); }
    public Optional<Employee> getEmployeeByUserId(Long userId) { return empRepo.findByUserId(userId); }

    public Employee saveEmployee(Employee emp) { return empRepo.save(emp); }

    public Employee createEmployee(User user, Employee emp) {
        User saved = saveUser(user);
        emp.setUser(saved);
        return empRepo.save(emp);
    }

    public void deleteEmployee(Long id) {
        empRepo.findById(id).ifPresent(e -> {
            empRepo.delete(e);
            userRepo.delete(e.getUser());
        });
    }

    // ==================== CUSTOMER ====================
    public List<Customer> getAllCustomers() { return custRepo.findAll(); }
    public Optional<Customer> getCustomerById(Long id) { return custRepo.findById(id); }
    public Optional<Customer> getCustomerByUserId(Long userId) { return custRepo.findByUserId(userId); }
    public List<Customer> searchCustomers(String q) { return custRepo.searchCustomers(q); }

    public Customer saveCustomer(Customer c) { return custRepo.save(c); }

    public Customer createCustomer(User user, Customer customer) {
        User saved = saveUser(user);
        customer.setUser(saved);
        return custRepo.save(customer);
    }

    public void deleteCustomer(Long id) { custRepo.deleteById(id); }

    // ==================== LEAD ====================
    public List<Lead> getAllLeads() { return leadRepo.findAll(); }
    public Optional<Lead> getLeadById(Long id) { return leadRepo.findById(id); }
    public List<Lead> searchLeads(String q) { return leadRepo.searchLeads(q); }
    public Lead saveLead(Lead l) { return leadRepo.save(l); }
    public void deleteLead(Long id) { leadRepo.deleteById(id); }

    public Customer convertLeadToCustomer(Long leadId, User user) {
        Lead lead = leadRepo.findById(leadId).orElseThrow();
        user.setRole("CUSTOMER");
        User saved = saveUser(user);

        Customer customer = new Customer();
        customer.setUser(saved);
        customer.setCompanyName(lead.getCompany());
        customer.setIndustry(lead.getIndustry());
        customer.setSource(lead.getSource());
        customer.setSegment("NEW");
        Customer savedCust = custRepo.save(customer);

        lead.setStatus("CONVERTED");
        lead.setConvertedAt(LocalDateTime.now());
        lead.setConvertedCustomer(savedCust);
        leadRepo.save(lead);

        return savedCust;
    }

    // ==================== OPPORTUNITY ====================
    public List<Opportunity> getAllOpportunities() { return oppRepo.findAll(); }
    public Optional<Opportunity> getOpportunityById(Long id) { return oppRepo.findById(id); }
    public Opportunity saveOpportunity(Opportunity o) { return oppRepo.save(o); }
    public void deleteOpportunity(Long id) { oppRepo.deleteById(id); }

    // ==================== CONTACT ====================
    public List<Contact> getAllContacts() { return contactRepo.findAll(); }
    public List<Contact> getContactsByCustomer(Long customerId) { return contactRepo.findByCustomerId(customerId); }
    public Optional<Contact> getContactById(Long id) { return contactRepo.findById(id); }
    public Contact saveContact(Contact c) { return contactRepo.save(c); }
    public void deleteContact(Long id) { contactRepo.deleteById(id); }

    // ==================== INTERACTION ====================
    public List<Interaction> getAllInteractions() { return interactionRepo.findAll(); }
    public List<Interaction> getInteractionsByCustomer(Long customerId) { return interactionRepo.findByCustomerIdOrderByInteractionDateDesc(customerId); }
    public Interaction saveInteraction(Interaction i) { return interactionRepo.save(i); }
    public void deleteInteraction(Long id) { interactionRepo.deleteById(id); }

    // ==================== CALL ====================
    public List<Call> getAllCalls() { return callRepo.findAll(); }
    public List<Call> getCallsByCustomer(Long customerId) { return callRepo.findByCustomerIdOrderByCallDateDesc(customerId); }
    public Optional<Call> getCallById(Long id) { return callRepo.findById(id); }
    public Call saveCall(Call c) { return callRepo.save(c); }
    public void deleteCall(Long id) { callRepo.deleteById(id); }

    // ==================== MEETING ====================
    public List<Meeting> getAllMeetings() { return meetingRepo.findAll(); }
    public List<Meeting> getMeetingsByCustomer(Long customerId) { return meetingRepo.findByCustomerIdOrderByStartTimeDesc(customerId); }
    public Optional<Meeting> getMeetingById(Long id) { return meetingRepo.findById(id); }
    public Meeting saveMeeting(Meeting m) { return meetingRepo.save(m); }
    public void deleteMeeting(Long id) { meetingRepo.deleteById(id); }

    // ==================== FOLLOWUP ====================
    public List<Followup> getAllFollowups() { return followupRepo.findAll(); }
    public Optional<Followup> getFollowupById(Long id) { return followupRepo.findById(id); }
    public Followup saveFollowup(Followup f) { return followupRepo.save(f); }
    public void deleteFollowup(Long id) { followupRepo.deleteById(id); }

    // ==================== INQUIRY ====================
    public List<Inquiry> getAllInquiries() { return inquiryRepo.findAll(); }
    public Optional<Inquiry> getInquiryById(Long id) { return inquiryRepo.findById(id); }
    public Inquiry saveInquiry(Inquiry i) { return inquiryRepo.save(i); }
    public void deleteInquiry(Long id) { inquiryRepo.deleteById(id); }

    // ==================== COMPLAINT ====================
    public List<Complaint> getAllComplaints() { return complaintRepo.findAll(); }
    public Optional<Complaint> getComplaintById(Long id) { return complaintRepo.findById(id); }
    public Complaint saveComplaint(Complaint c) { return complaintRepo.save(c); }
    public void deleteComplaint(Long id) { complaintRepo.deleteById(id); }

    // ==================== TICKET ====================
    public List<Ticket> getAllTickets() { return ticketRepo.findAll(); }
    public Optional<Ticket> getTicketById(Long id) { return ticketRepo.findById(id); }
    public Ticket saveTicket(Ticket t) { return ticketRepo.save(t); }
    public void deleteTicket(Long id) { ticketRepo.deleteById(id); }

    // ==================== FEEDBACK ====================
    public List<Feedback> getAllFeedbacks() { return feedbackRepo.findAll(); }
    public Optional<Feedback> getFeedbackById(Long id) { return feedbackRepo.findById(id); }
    public Feedback saveFeedback(Feedback f) { return feedbackRepo.save(f); }
    public void deleteFeedback(Long id) { feedbackRepo.deleteById(id); }

    // ==================== SURVEY ====================
    public List<Survey> getAllSurveys() { return surveyRepo.findAll(); }
    public Optional<Survey> getSurveyById(Long id) { return surveyRepo.findById(id); }
    public Survey saveSurvey(Survey s) { return surveyRepo.save(s); }
    public void deleteSurvey(Long id) { surveyRepo.deleteById(id); }

    // ==================== PRODUCT ====================
    public List<Product> getAllProducts() { return productRepo.findAll(); }
    public List<Product> getActiveProducts() { return productRepo.findByActiveTrue(); }
    public Optional<Product> getProductById(Long id) { return productRepo.findById(id); }
    public Product saveProduct(Product p) { return productRepo.save(p); }
    public void deleteProduct(Long id) { productRepo.deleteById(id); }

    // ==================== SERVICE ====================
    public List<ServiceEntity> getAllServices() { return serviceRepo.findAll(); }
    public List<ServiceEntity> getActiveServices() { return serviceRepo.findByActiveTrue(); }
    public Optional<ServiceEntity> getServiceById(Long id) { return serviceRepo.findById(id); }
    public ServiceEntity saveService(ServiceEntity s) { return serviceRepo.save(s); }
    public void deleteService(Long id) { serviceRepo.deleteById(id); }

    // ==================== QUOTATION ====================
    public List<Quotation> getAllQuotations() { return quotationRepo.findAll(); }
    public Optional<Quotation> getQuotationById(Long id) { return quotationRepo.findById(id); }
    public Quotation saveQuotation(Quotation q) { return quotationRepo.save(q); }
    public void deleteQuotation(Long id) { quotationRepo.deleteById(id); }

    // ==================== ORDER ====================
    public List<Order> getAllOrders() { return orderRepo.findAll(); }
    public Optional<Order> getOrderById(Long id) { return orderRepo.findById(id); }
    public Order saveOrder(Order o) { return orderRepo.save(o); }
    public void deleteOrder(Long id) { orderRepo.deleteById(id); }

    // ==================== INVOICE ====================
    public List<Invoice> getAllInvoices() { return invoiceRepo.findAll(); }
    public Optional<Invoice> getInvoiceById(Long id) { return invoiceRepo.findById(id); }
    public Invoice saveInvoice(Invoice i) { return invoiceRepo.save(i); }
    public void deleteInvoice(Long id) { invoiceRepo.deleteById(id); }

    // ==================== PAYMENT ====================
    public List<Payment> getAllPayments() { return paymentRepo.findAll(); }
    public Optional<Payment> getPaymentById(Long id) { return paymentRepo.findById(id); }
    public Payment savePayment(Payment p) { return paymentRepo.save(p); }
    public void deletePayment(Long id) { paymentRepo.deleteById(id); }

    // ==================== DOCUMENT ====================
    public List<Document> getAllDocuments() { return docRepo.findAll(); }
    public List<Document> getDocumentsByCustomer(Long customerId) { return docRepo.findByCustomerId(customerId); }
    public Optional<Document> getDocumentById(Long id) { return docRepo.findById(id); }
    public Document saveDocument(Document d) { return docRepo.save(d); }
    public void deleteDocument(Long id) { docRepo.deleteById(id); }

    // ==================== TASK ====================
    public List<Task> getAllTasks() { return taskRepo.findAll(); }
    public Optional<Task> getTaskById(Long id) { return taskRepo.findById(id); }
    public List<Task> getTasksByEmployee(Long empId) { return taskRepo.findByAssignedToId(empId); }
    public Task saveTask(Task t) { return taskRepo.save(t); }
    public void deleteTask(Long id) { taskRepo.deleteById(id); }

    // ==================== NOTIFICATION ====================
    public List<Notification> getUnreadNotifications(Long userId) { return notifRepo.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId); }
    public Long countUnreadNotifications(Long userId) { return notifRepo.countByUserIdAndReadFalse(userId); }

    public void createNotification(Long userId, String title, String message, String type, String link) {
        userRepo.findById(userId).ifPresent(u -> {
            Notification n = new Notification();
            n.setUser(u);
            n.setTitle(title);
            n.setMessage(message);
            n.setType(type);
            n.setLink(link);
            notifRepo.save(n);
        });
    }

    public void markAllNotificationsRead(Long userId) {
        notifRepo.findByUserIdAndReadFalseOrderByCreatedAtDesc(userId).forEach(n -> {
            n.setRead(true);
            notifRepo.save(n);
        });
    }

    // ==================== DASHBOARD ====================
    public Map<String, Object> getDashboardStats() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomers", custRepo.countActiveCustomers());
        stats.put("totalLeads", leadRepo.count());
        stats.put("newLeads", leadRepo.countByStatus("NEW"));
        stats.put("convertedLeads", leadRepo.countByStatus("CONVERTED"));
        stats.put("openTickets", ticketRepo.countByStatus("OPEN"));
        stats.put("openComplaints", complaintRepo.countByStatus("OPEN"));
        stats.put("pendingTasks", taskRepo.countByStatus("PENDING"));
        stats.put("pendingFollowups", followupRepo.countPending());
        stats.put("totalOrders", orderRepo.count());
        stats.put("totalRevenue", orderRepo.totalSalesValue());
        stats.put("totalPaymentsCollected", paymentRepo.totalCollected());
        stats.put("averageFeedbackRating", feedbackRepo.averageRating());
        stats.put("recentLeads", leadRepo.findByOrderByCreatedAtDesc().stream().limit(5).toList());
        stats.put("recentOpportunities", oppRepo.findByOrderByCreatedAtDesc().stream().limit(5).toList());
        stats.put("leadStatusCounts", leadRepo.countByStatus());
        stats.put("orderStatusCounts", orderRepo.countByStatus());
        return stats;
    }
}
