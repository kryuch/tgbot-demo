package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.irlix.partners.model.Response;
import ru.irlix.partners.service.ResponseService;
import ru.irlix.partners.util.PageDataBuilder;

import java.util.Optional;


@Controller
@RequestMapping("/responce")
@RequiredArgsConstructor
public class ResponcesController {

    private final ResponseService responseService;

    @GetMapping("/list")
    public String index(
            Model model,
            @RequestParam("page") Optional<Integer> page,
            @RequestParam("size") Optional<Integer> size,
            @RequestParam("sort") Optional<String> sort,
            @RequestParam("dir") Optional<String> dir
    ) {
        Page<Response> items = responseService.getAll(PageDataBuilder.createPage(page, size, sort, dir));
        model = PageDataBuilder.addPaginationToModel(model, items.getTotalPages());
        model.addAttribute("items", items);
        model.addAttribute("page", "responce/list");
        return "page";
    }

}
