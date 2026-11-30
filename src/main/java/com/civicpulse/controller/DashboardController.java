
package com.civicpulse.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {

    @GetMapping("/")
    public String dashboard(Model model) {

        model.addAttribute("projectName", "CIVIC PULSE");
        model.addAttribute("reportedIssues", 24);
        model.addAttribute("highRiskAreas", 5);
        model.addAttribute("environmentHealth", 78);
        model.addAttribute("predictedRisks", 8);

        return "index";
    }
}
