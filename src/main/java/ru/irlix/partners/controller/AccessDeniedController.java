package ru.irlix.partners.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccessDeniedController {

    @GetMapping("${keycloack.access.denied.url}")
    public String index(Model model) {
        model.addAttribute("page", "access-denied");
        return "page";
    }
}