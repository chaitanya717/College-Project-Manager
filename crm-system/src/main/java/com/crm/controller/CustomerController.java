package com.crm.controller;

import com.crm.entity.*;
import com.crm.service.CrmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private CrmService crmService;

    private void addCommon(Model model, UserDetails ud) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        model.addAttribute("currentUser", u);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(u != null ? u.getId() : 0L));
    }

    @GetMapping
    public String list(@RequestParam(required = false) String search,
                       @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        List<Customer> customers = (search != null && !search.isBlank())
                ? crmService.searchCustomers(search)
                : crmService.getAllCustomers();
        model.addAttribute("customers", customers);
        model.addAttribute("search", search);
        return "customer/list";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("customer", new Customer());
        model.addAttribute("user", new User());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("segments", List.of("NEW", "REGULAR", "PREMIUM", "VIP"));
        model.addAttribute("sources", List.of("WEBSITE", "REFERRAL", "SOCIAL_MEDIA", "COLD_CALL", "EMAIL", "EVENT"));
        return "customer/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute User user, @ModelAttribute Customer customer, RedirectAttributes ra) {
        try {
            if (user.getId() == null) {
                crmService.createCustomer(user, customer);
            } else {
                User existing = crmService.getUserById(user.getId()).orElseThrow();
                existing.setName(user.getName());
                existing.setPhone(user.getPhone());
                crmService.saveUser(existing);
                customer.setUser(existing);
                crmService.saveCustomer(customer);
            }
            ra.addFlashAttribute("success", "Customer saved successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Error saving customer: " + e.getMessage());
        }
        return "redirect:/customers";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        Customer c = crmService.getCustomerById(id).orElseThrow();
        model.addAttribute("customer", c);
        model.addAttribute("contacts", crmService.getContactsByCustomer(id));
        model.addAttribute("interactions", crmService.getInteractionsByCustomer(id));
        model.addAttribute("calls", crmService.getCallsByCustomer(id));
        model.addAttribute("meetings", crmService.getMeetingsByCustomer(id));
        model.addAttribute("documents", crmService.getDocumentsByCustomer(id));
        return "customer/view";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        Customer c = crmService.getCustomerById(id).orElseThrow();
        model.addAttribute("customer", c);
        model.addAttribute("user", c.getUser());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("segments", List.of("NEW", "REGULAR", "PREMIUM", "VIP"));
        model.addAttribute("sources", List.of("WEBSITE", "REFERRAL", "SOCIAL_MEDIA", "COLD_CALL", "EMAIL", "EVENT"));
        return "customer/form";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            crmService.deleteCustomer(id);
            ra.addFlashAttribute("success", "Customer deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Cannot delete customer.");
        }
        return "redirect:/customers";
    }

    @GetMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id, RedirectAttributes ra) {
        Customer c = crmService.getCustomerById(id).orElseThrow();
        c.setActive(!c.isActive());
        crmService.saveCustomer(c);
        ra.addFlashAttribute("success", "Customer status updated.");
        return "redirect:/customers";
    }
}
