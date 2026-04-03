package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import ru.irlix.partners.model.statistic.*;
import ru.irlix.partners.service.LogService;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.util.PageDataBuilder;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/logs")
@RequiredArgsConstructor
public class LogController {

    private final LogService logService;
    private final UserService userService;

    @RequestMapping("/list")
    public String getList(
            Model model,
            HttpSession session,
            @ModelAttribute @Valid Filter filter,
            @RequestParam("page") Optional<Integer> page,
            @RequestParam("size") Optional<Integer> size,
            @RequestParam("sort") Optional<String> sort,
            @RequestParam("dir") Optional<String> dir
    ) {
        if (page.isPresent()) {
            filter = (Filter) session.getAttribute("filter");
        }
        else {
            session.setAttribute("filter", filter);
        }
        Page<Log> items = logService.getAll(filter, PageDataBuilder.createPage(page, size, sort, dir));
        model = PageDataBuilder.addPaginationToModel(model, items.getTotalPages());
        model.addAttribute("items", items);
        model.addAttribute("users", userService.getAll());
        model.addAttribute("commands", ClickCommandType.values());
        model.addAttribute("filter", filter);
        model.addAttribute("page", "logs/list");
        return "page";
    }

    @RequestMapping("/statistic")
    public String getStatistic(
            Model model,
            @ModelAttribute @Valid Filter filter
    ) {
        model.addAttribute("users", userService.getAll());
        model.addAttribute("filter", filter);
        model.addAttribute("items", logService.getCommandStatistic(filter));
        model.addAttribute("page", "logs/statistic");
        return "page";
    }

    @RequestMapping("/chart")
    public String getChart(
            Model model,
            @ModelAttribute @Valid Filter filter
    ) {
        model.addAttribute("values",  logService.getPoints(filter));

        model.addAttribute("page", "logs/chart");
        model.addAttribute("users", userService.getAll());
        model.addAttribute("groups", GroupType.values());
        model.addAttribute("commands", ClickCommandType.values());
        model.addAttribute("filter", filter);
        return "page";
    }
}
