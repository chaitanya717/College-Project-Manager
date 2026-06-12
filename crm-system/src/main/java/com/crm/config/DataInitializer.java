package com.crm.config;

import com.crm.entity.*;
import com.crm.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired private UserRepository userRepo;
    @Autowired private EmployeeRepository empRepo;
    @Autowired private CustomerRepository custRepo;
    @Autowired private LeadRepository leadRepo;
    @Autowired private ProductRepository productRepo;
    @Autowired private ServiceEntityRepository serviceRepo;
    @Autowired private NotificationRepository notifRepo;
    @Autowired private PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (userRepo.count() > 0) return; // Already seeded

        System.out.println("Seeding initial data...");

        // ========== ADMIN ==========
        User adminUser = new User();
        adminUser.setName("Super Admin");
        adminUser.setEmail("admin@crm.com");
        adminUser.setPassword(passwordEncoder.encode("admin123"));
        adminUser.setRole("ADMIN");
        adminUser.setPhone("9876543210");
        adminUser.setActive(true);
        userRepo.save(adminUser);

        // ========== EMPLOYEES ==========
        User emp1User = new User();
        emp1User.setName("Rahul Sharma");
        emp1User.setEmail("rahul@crm.com");
        emp1User.setPassword(passwordEncoder.encode("emp123"));
        emp1User.setRole("EMPLOYEE");
        emp1User.setPhone("9876543211");
        emp1User.setActive(true);
        userRepo.save(emp1User);

        Employee emp1 = new Employee();
        emp1.setUser(emp1User);
        emp1.setEmployeeCode("EMP001");
        emp1.setDepartment("Sales");
        emp1.setDesignation("Sales Executive");
        emp1.setDateOfJoining(LocalDate.of(2022, 1, 15));
        emp1.setSalary(45000.0);
        emp1.setTotalLeadsAssigned(15);
        emp1.setTotalLeadsConverted(8);
        emp1.setPerformanceRating(4.2);
        empRepo.save(emp1);

        User emp2User = new User();
        emp2User.setName("Priya Patel");
        emp2User.setEmail("priya@crm.com");
        emp2User.setPassword(passwordEncoder.encode("emp123"));
        emp2User.setRole("EMPLOYEE");
        emp2User.setPhone("9876543212");
        emp2User.setActive(true);
        userRepo.save(emp2User);

        Employee emp2 = new Employee();
        emp2.setUser(emp2User);
        emp2.setEmployeeCode("EMP002");
        emp2.setDepartment("Support");
        emp2.setDesignation("Support Manager");
        emp2.setDateOfJoining(LocalDate.of(2021, 6, 1));
        emp2.setSalary(55000.0);
        emp2.setTotalLeadsAssigned(10);
        emp2.setTotalLeadsConverted(6);
        emp2.setPerformanceRating(4.6);
        empRepo.save(emp2);

        User emp3User = new User();
        emp3User.setName("Amit Kumar");
        emp3User.setEmail("amit@crm.com");
        emp3User.setPassword(passwordEncoder.encode("emp123"));
        emp3User.setRole("EMPLOYEE");
        emp3User.setPhone("9876543213");
        emp3User.setActive(true);
        userRepo.save(emp3User);

        Employee emp3 = new Employee();
        emp3.setUser(emp3User);
        emp3.setEmployeeCode("EMP003");
        emp3.setDepartment("Marketing");
        emp3.setDesignation("Marketing Executive");
        emp3.setDateOfJoining(LocalDate.of(2023, 3, 20));
        emp3.setSalary(40000.0);
        emp3.setTotalLeadsAssigned(20);
        emp3.setTotalLeadsConverted(12);
        emp3.setPerformanceRating(4.0);
        empRepo.save(emp3);

        // ========== CUSTOMERS ==========
        User cust1User = new User();
        cust1User.setName("Anita Desai");
        cust1User.setEmail("anita@example.com");
        cust1User.setPassword(passwordEncoder.encode("cust123"));
        cust1User.setRole("CUSTOMER");
        cust1User.setPhone("9876543220");
        cust1User.setActive(true);
        userRepo.save(cust1User);

        Customer cust1 = new Customer();
        cust1.setUser(cust1User);
        cust1.setCompanyName("Desai Enterprises");
        cust1.setIndustry("Manufacturing");
        cust1.setCity("Mumbai");
        cust1.setState("Maharashtra");
        cust1.setCountry("India");
        cust1.setSegment("PREMIUM");
        cust1.setSource("REFERRAL");
        cust1.setAssignedEmployee(emp1);
        cust1.setTotalOrders(5);
        cust1.setTotalRevenue(250000.0);
        cust1.setSatisfactionScore(4.5);
        custRepo.save(cust1);

        User cust2User = new User();
        cust2User.setName("Vikram Singh");
        cust2User.setEmail("vikram@example.com");
        cust2User.setPassword(passwordEncoder.encode("cust123"));
        cust2User.setRole("CUSTOMER");
        cust2User.setPhone("9876543221");
        cust2User.setActive(true);
        userRepo.save(cust2User);

        Customer cust2 = new Customer();
        cust2.setUser(cust2User);
        cust2.setCompanyName("Singh Tech Solutions");
        cust2.setIndustry("Technology");
        cust2.setCity("Pune");
        cust2.setState("Maharashtra");
        cust2.setCountry("India");
        cust2.setSegment("VIP");
        cust2.setSource("WEBSITE");
        cust2.setAssignedEmployee(emp2);
        cust2.setTotalOrders(12);
        cust2.setTotalRevenue(580000.0);
        cust2.setSatisfactionScore(4.8);
        custRepo.save(cust2);

        User cust3User = new User();
        cust3User.setName("Meera Joshi");
        cust3User.setEmail("meera@example.com");
        cust3User.setPassword(passwordEncoder.encode("cust123"));
        cust3User.setRole("CUSTOMER");
        cust3User.setPhone("9876543222");
        cust3User.setActive(true);
        userRepo.save(cust3User);

        Customer cust3 = new Customer();
        cust3.setUser(cust3User);
        cust3.setCompanyName("Joshi Retail");
        cust3.setIndustry("Retail");
        cust3.setCity("Delhi");
        cust3.setState("Delhi");
        cust3.setCountry("India");
        cust3.setSegment("REGULAR");
        cust3.setSource("SOCIAL_MEDIA");
        cust3.setAssignedEmployee(emp3);
        cust3.setTotalOrders(3);
        cust3.setTotalRevenue(85000.0);
        custRepo.save(cust3);

        // ========== LEADS ==========
        Lead lead1 = new Lead();
        lead1.setName("Sanjay Mehta");
        lead1.setEmail("sanjay@mehta.com");
        lead1.setPhone("9876543230");
        lead1.setCompany("Mehta Industries");
        lead1.setIndustry("Automotive");
        lead1.setSource("COLD_CALL");
        lead1.setStatus("QUALIFIED");
        lead1.setPriority("HIGH");
        lead1.setLeadValue(150000.0);
        lead1.setExpectedCloseDate(LocalDate.now().plusDays(30));
        lead1.setAssignedTo(emp1);
        lead1.setNotes("Very interested in our premium package. Follow up weekly.");
        leadRepo.save(lead1);

        Lead lead2 = new Lead();
        lead2.setName("Pooja Nair");
        lead2.setEmail("pooja@nair.com");
        lead2.setPhone("9876543231");
        lead2.setCompany("Nair Consultancy");
        lead2.setIndustry("Consulting");
        lead2.setSource("WEBSITE");
        lead2.setStatus("NEW");
        lead2.setPriority("MEDIUM");
        lead2.setLeadValue(80000.0);
        lead2.setAssignedTo(emp2);
        leadRepo.save(lead2);

        Lead lead3 = new Lead();
        lead3.setName("Ravi Reddy");
        lead3.setEmail("ravi@reddy.com");
        lead3.setPhone("9876543232");
        lead3.setCompany("Reddy Pharma");
        lead3.setIndustry("Pharmaceuticals");
        lead3.setSource("EVENT");
        lead3.setStatus("PROPOSAL");
        lead3.setPriority("HIGH");
        lead3.setLeadValue(300000.0);
        lead3.setExpectedCloseDate(LocalDate.now().plusDays(15));
        lead3.setAssignedTo(emp3);
        leadRepo.save(lead3);

        Lead lead4 = new Lead();
        lead4.setName("Deepa Iyer");
        lead4.setEmail("deepa@iyer.com");
        lead4.setPhone("9876543233");
        lead4.setCompany("Iyer Textiles");
        lead4.setIndustry("Textiles");
        lead4.setSource("REFERRAL");
        lead4.setStatus("CONTACTED");
        lead4.setPriority("LOW");
        lead4.setLeadValue(50000.0);
        lead4.setAssignedTo(emp1);
        leadRepo.save(lead4);

        Lead lead5 = new Lead();
        lead5.setName("Suresh Gupta");
        lead5.setEmail("suresh@gupta.com");
        lead5.setPhone("9876543234");
        lead5.setCompany("Gupta Constructions");
        lead5.setIndustry("Construction");
        lead5.setSource("EMAIL");
        lead5.setStatus("NEGOTIATION");
        lead5.setPriority("HIGH");
        lead5.setLeadValue(500000.0);
        lead5.setExpectedCloseDate(LocalDate.now().plusDays(7));
        lead5.setAssignedTo(emp2);
        leadRepo.save(lead5);

        // ========== PRODUCTS ==========
        Product p1 = new Product();
        p1.setName("CRM Starter Pack");
        p1.setProductCode("PRD001");
        p1.setCategory("Software");
        p1.setDescription("Entry level CRM solution for small businesses");
        p1.setPrice(9999.0);
        p1.setTaxRate(18.0);
        p1.setUnit("License");
        p1.setActive(true);
        productRepo.save(p1);

        Product p2 = new Product();
        p2.setName("CRM Professional");
        p2.setProductCode("PRD002");
        p2.setCategory("Software");
        p2.setDescription("Professional CRM with advanced analytics");
        p2.setPrice(29999.0);
        p2.setTaxRate(18.0);
        p2.setUnit("License");
        p2.setActive(true);
        productRepo.save(p2);

        Product p3 = new Product();
        p3.setName("CRM Enterprise");
        p3.setProductCode("PRD003");
        p3.setCategory("Software");
        p3.setDescription("Enterprise-grade CRM with unlimited users");
        p3.setPrice(99999.0);
        p3.setTaxRate(18.0);
        p3.setUnit("License");
        p3.setActive(true);
        productRepo.save(p3);

        // ========== SERVICES ==========
        ServiceEntity s1 = new ServiceEntity();
        s1.setName("Implementation Service");
        s1.setServiceCode("SRV001");
        s1.setCategory("Professional Services");
        s1.setDescription("Complete CRM setup and configuration");
        s1.setPrice(15000.0);
        s1.setDurationHours(40);
        s1.setActive(true);
        serviceRepo.save(s1);

        ServiceEntity s2 = new ServiceEntity();
        s2.setName("Training Service");
        s2.setServiceCode("SRV002");
        s2.setCategory("Training");
        s2.setDescription("User training and onboarding for your team");
        s2.setPrice(8000.0);
        s2.setDurationHours(16);
        s2.setActive(true);
        serviceRepo.save(s2);

        ServiceEntity s3 = new ServiceEntity();
        s3.setName("Annual Maintenance");
        s3.setServiceCode("SRV003");
        s3.setCategory("Maintenance");
        s3.setDescription("Annual maintenance and support contract");
        s3.setPrice(12000.0);
        s3.setDurationHours(0);
        s3.setActive(true);
        serviceRepo.save(s3);

        // ========== NOTIFICATIONS for Admin ==========
        Notification n1 = new Notification();
        n1.setUser(adminUser);
        n1.setTitle("Welcome to CRM System!");
        n1.setMessage("Your CRM system is ready. Start by adding customers and leads.");
        n1.setType("SUCCESS");
        n1.setLink("/dashboard");
        notifRepo.save(n1);

        Notification n2 = new Notification();
        n2.setUser(adminUser);
        n2.setTitle("New Lead: Suresh Gupta");
        n2.setMessage("High-priority lead worth ₹5,00,000 is in negotiation stage.");
        n2.setType("WARNING");
        n2.setLink("/leads");
        notifRepo.save(n2);

        System.out.println("✅ Seed data loaded successfully!");
        System.out.println("   Admin: admin@crm.com / admin123");
        System.out.println("   Employee: rahul@crm.com / emp123");
        System.out.println("   Customer: anita@example.com / cust123");
    }
}
