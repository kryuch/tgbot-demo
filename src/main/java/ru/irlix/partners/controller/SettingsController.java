package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.irlix.partners.model.SettingsWrapper;
import ru.irlix.partners.service.SettingService;

import javax.validation.Valid;

@Controller
@RequestMapping("/settings")
@RequiredArgsConstructor
public class SettingsController {

    private final SettingService settingService;

    @GetMapping("/list")
    public String index(Model model) {
        model.addAttribute("items", new SettingsWrapper(settingService.getAll()));
        model.addAttribute("page", "settings/list");
        return "page";
    }

    @PostMapping(value = "/save")
    public String save(@ModelAttribute @Valid SettingsWrapper values, BindingResult result, Model model) {
        settingService.save(values);
        return "redirect:/settings/list";
    }
}
