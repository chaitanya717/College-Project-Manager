package com.crm.controller;

import com.crm.entity.*;
import com.crm.service.CrmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Map;

@Controller
public class DashboardController {

    @Autowired
    private CrmService crmService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = crmService.getUserByEmail(userDetails.getUsername()).orElse(null);
        model.addAttribute("currentUser", user);

        Map<String, Object> stats = crmService.getDashboardStats();
        model.addAttribute("stats", stats);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(user != null ? user.getId() : 0L));

        return "dashboard";
    }

    @GetMapping("/")
    public String home() {
        return "redirect:/dashboard";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = crmService.getUserByEmail(userDetails.getUsername()).orElse(null);
        model.addAttribute("currentUser", user);
        if (user != null && "EMPLOYEE".equals(user.getRole())) {
            model.addAttribute("employee", crmService.getEmployeeByUserId(user.getId()).orElse(null));
        }
        if (user != null && "CUSTOMER".equals(user.getRole())) {
            model.addAttribute("customer", crmService.getCustomerByUserId(user.getId()).orElse(null));
        }
        return "profile";
    }
}
