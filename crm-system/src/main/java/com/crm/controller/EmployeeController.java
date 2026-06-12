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
@RequestMapping("/employees")
public class EmployeeController {

    @Autowired
    private CrmService crmService;

    private void addCommon(Model model, UserDetails ud) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        model.addAttribute("currentUser", u);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(u != null ? u.getId() : 0L));
    }

    @GetMapping
    public String list(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("employees", crmService.getAllEmployees());
        return "employee/list";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("employee", new Employee());
        model.addAttribute("user", new User());
        model.addAttribute("departments", List.of("Sales", "Support", "Marketing", "Finance", "HR", "Operations", "Technical"));
        return "employee/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute User user, @ModelAttribute Employee employee, RedirectAttributes ra) {
        try {
            if (employee.getId() == null) {
                crmService.createEmployee(user, employee);
            } else {
                Employee existing = crmService.getEmployeeById(employee.getId()).orElseThrow();
                User existingUser = existing.getUser();
                existingUser.setName(user.getName());
                existingUser.setPhone(user.getPhone());
                crmService.saveUser(existingUser);
                existing.setDepartment(employee.getDepartment());
                existing.setDesignation(employee.getDesignation());
                existing.setSalary(employee.getSalary());
                existing.setPerformanceRating(employee.getPerformanceRating());
                crmService.saveEmployee(existing);
            }
            ra.addFlashAttribute("success", "Employee saved successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Error: " + e.getMessage());
        }
        return "redirect:/employees";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("employee", crmService.getEmployeeById(id).orElseThrow());
        model.addAttribute("tasks", crmService.getTasksByEmployee(id));
        return "employee/view";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        Employee emp = crmService.getEmployeeById(id).orElseThrow();
        model.addAttribute("employee", emp);
        model.addAttribute("user", emp.getUser());
        model.addAttribute("departments", List.of("Sales", "Support", "Marketing", "Finance", "HR", "Operations", "Technical"));
        return "employee/form";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        try {
            crmService.deleteEmployee(id);
            ra.addFlashAttribute("success", "Employee deleted.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Cannot delete employee.");
        }
        return "redirect:/employees";
    }

    @GetMapping("/{id}/toggle")
    public String toggle(@PathVariable Long id, RedirectAttributes ra) {
        Employee emp = crmService.getEmployeeById(id).orElseThrow();
        crmService.toggleUserStatus(emp.getUser().getId());
        ra.addFlashAttribute("success", "Employee status updated.");
        return "redirect:/employees";
    }
}
