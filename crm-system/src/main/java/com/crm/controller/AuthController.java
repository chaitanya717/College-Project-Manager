package com.crm.controller;

import com.crm.entity.User;
import com.crm.service.CrmService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class AuthController {

    @Autowired
    private CrmService crmService;

    @GetMapping("/login")
    public String login(@RequestParam(required = false) String error,
                        @RequestParam(required = false) String logout,
                        @RequestParam(required = false) String expired,
                        Model model) {
        if (error != null) model.addAttribute("error", "Invalid email or password.");
        if (logout != null) model.addAttribute("message", "You have been logged out successfully.");
        if (expired != null) model.addAttribute("error", "Session expired. Please login again.");
        return "login";
    }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String register(@ModelAttribute User user, RedirectAttributes ra) {
        if (crmService.getUserByEmail(user.getEmail()).isPresent()) {
            ra.addFlashAttribute("error", "Email already registered.");
            return "redirect:/register";
        }
        user.setRole("CUSTOMER");
        User saved = crmService.saveUser(user);
        com.crm.entity.Customer customer = new com.crm.entity.Customer();
        customer.setUser(saved);
        customer.setSegment("NEW");
        crmService.saveCustomer(customer);
        ra.addFlashAttribute("success", "Registration successful! Please login.");
        return "redirect:/login";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "error/403";
    }

    @GetMapping("/change-password")
    public String changePasswordPage() {
        return "change-password";
    }

    @PostMapping("/change-password")
    public String changePassword(@AuthenticationPrincipal UserDetails userDetails,
                                  @RequestParam String currentPassword,
                                  @RequestParam String newPassword,
                                  @RequestParam String confirmPassword,
                                  RedirectAttributes ra) {
        User user = crmService.getUserByEmail(userDetails.getUsername()).orElse(null);
        if (user == null) { ra.addFlashAttribute("error", "User not found."); return "redirect:/change-password"; }
        if (!crmService.verifyPassword(user.getId(), currentPassword)) { ra.addFlashAttribute("error", "Current password is incorrect."); return "redirect:/change-password"; }
        if (!newPassword.equals(confirmPassword)) { ra.addFlashAttribute("error", "New passwords do not match."); return "redirect:/change-password"; }
        crmService.changePassword(user.getId(), newPassword);
        ra.addFlashAttribute("success", "Password changed successfully.");
        return "redirect:/change-password";
    }
}
