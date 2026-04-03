package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.irlix.partners.model.News;
import ru.irlix.partners.service.NewsService;
import ru.irlix.partners.util.PageDataBuilder;

import javax.validation.Valid;
import java.util.Objects;
import java.util.Optional;

@Controller
@RequestMapping("/news")
@RequiredArgsConstructor
public class NewsController {

    private final NewsService newsService;

    @GetMapping("/list")
    public String getList(
            Model model,
            @RequestParam("page") Optional<Integer> page,
            @RequestParam("size") Optional<Integer> size,
            @RequestParam("sort") Optional<String> sort,
            @RequestParam("dir") Optional<String> dir
    ) {
        Page<News> items = newsService.getAll(PageDataBuilder.createPage(page, size, sort, dir));
        model = PageDataBuilder.addPaginationToModel(model, items.getTotalPages());
        model.addAttribute("items", items);

        model.addAttribute("page", "news/list");
        return "page";
    }

    @RequestMapping(value = "/add")
    public String add(@ModelAttribute @Valid News news, BindingResult result, Model model) {
        if (result.hasErrors() || Objects.isNull(news.getText()) || news.getText().isEmpty()) {
            model.addAttribute("page", "news/add");
            return "page";
        } else {
            newsService.save(news);
            return "redirect:/news/list";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") long id, Model model) {
        model.addAttribute("item", newsService.get(id));
        model.addAttribute("page", "news/edit");
        return "page";
    }

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable("id") long id,
            @ModelAttribute @Valid News news,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            news.setId(id);
            model.addAttribute("page", "news/edit");
            return "page";
        }

        newsService.save(news);
        return "redirect:/news/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") long id) {
        newsService.remove(id);
        return "redirect:/news/list";
    }

    @PostMapping("/send/{id}")
    public String send(@PathVariable("id") long id) {
        newsService.send(id);
        return "redirect:/news/list";
    }
}
