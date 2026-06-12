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
@RequestMapping("/leads")
public class LeadController {

    @Autowired
    private CrmService crmService;

    private void addCommon(Model model, UserDetails ud) {
        User u = crmService.getUserByEmail(ud.getUsername()).orElse(null);
        model.addAttribute("currentUser", u);
        model.addAttribute("unreadCount", crmService.countUnreadNotifications(u != null ? u.getId() : 0L));
    }

    @GetMapping
    public String list(@RequestParam(required = false) String search,
                       @RequestParam(required = false) String status,
                       @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        List<Lead> leads;
        if (search != null && !search.isBlank()) leads = crmService.searchLeads(search);
        else if (status != null && !status.isBlank()) leads = crmService.getAllLeads().stream()
                .filter(l -> status.equals(l.getStatus())).toList();
        else leads = crmService.getAllLeads();
        model.addAttribute("leads", leads);
        model.addAttribute("search", search);
        model.addAttribute("selectedStatus", status);
        model.addAttribute("statuses", List.of("NEW","CONTACTED","QUALIFIED","PROPOSAL","NEGOTIATION","CONVERTED","LOST"));
        return "lead/list";
    }

    @GetMapping("/new")
    public String newForm(@AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("lead", new Lead());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("statuses", List.of("NEW","CONTACTED","QUALIFIED","PROPOSAL","NEGOTIATION","CONVERTED","LOST"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH"));
        model.addAttribute("sources", List.of("WEBSITE","REFERRAL","SOCIAL_MEDIA","COLD_CALL","EMAIL","EVENT"));
        return "lead/form";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute Lead lead, RedirectAttributes ra) {
        try {
            crmService.saveLead(lead);
            ra.addFlashAttribute("success", "Lead saved successfully.");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "Error: " + e.getMessage());
        }
        return "redirect:/leads";
    }

    @GetMapping("/{id}")
    public String view(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("lead", crmService.getLeadById(id).orElseThrow());
        return "lead/view";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("lead", crmService.getLeadById(id).orElseThrow());
        model.addAttribute("employees", crmService.getAllEmployees());
        model.addAttribute("statuses", List.of("NEW","CONTACTED","QUALIFIED","PROPOSAL","NEGOTIATION","CONVERTED","LOST"));
        model.addAttribute("priorities", List.of("LOW","MEDIUM","HIGH"));
        model.addAttribute("sources", List.of("WEBSITE","REFERRAL","SOCIAL_MEDIA","COLD_CALL","EMAIL","EVENT"));
        return "lead/form";
    }

    @GetMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes ra) {
        crmService.deleteLead(id);
        ra.addFlashAttribute("success", "Lead deleted.");
        return "redirect:/leads";
    }

    @GetMapping("/{id}/assign")
    public String assignForm(@PathVariable Long id, @AuthenticationPrincipal UserDetails ud, Model model) {
        addCommon(model, ud);
        model.addAttribute("lead", crmService.getLeadById(id).orElseThrow());
        model.addAttribute("employees", crmService.getAllEmployees());
        return "lead/assign";
    }

    @PostMapping("/{id}/assign")
    public String assign(@PathVariable Long id, @RequestParam Long employeeId, RedirectAttributes ra) {
        Lead lead = crmService.getLeadById(id).orElseThrow();
        Employee emp = crmService.getEmployeeById(employeeId).orElseThrow();
        lead.setAssignedTo(emp);
        crmService.saveLead(lead);
        ra.addFlashAttribute("success", "Lead assigned to " + emp.getUser().getName());
        return "redirect:/leads";
    }
}
