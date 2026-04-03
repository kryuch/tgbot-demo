package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ru.irlix.partners.model.Technology;
import ru.irlix.partners.model.Vacancy;
import ru.irlix.partners.service.TechnologyService;
import ru.irlix.partners.service.VacancyService;
import ru.irlix.partners.util.PageDataBuilder;

import javax.validation.Valid;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Controller
@RequestMapping("/vacancy")
@RequiredArgsConstructor
public class VacancyController {

    private final VacancyService vacancyService;
    private final TechnologyService technologyService;

    @GetMapping("/list")
    public String getList(
            Model model,
            @RequestParam("page") Optional<Integer> page,
            @RequestParam("size") Optional<Integer> size,
            @RequestParam("sort") Optional<String> sort,
            @RequestParam("dir") Optional<String> dir
    ) {
        Page<Vacancy> items = vacancyService.getAll(PageDataBuilder.createPage(page, size, sort, dir));
        model = PageDataBuilder.addPaginationToModel(model, items.getTotalPages());
        model.addAttribute("items", items);

        model.addAttribute("page", "vacancy/list");
        return "page";
    }

    @RequestMapping(value = "/add")
    public String add(@ModelAttribute @Valid Vacancy vacancy, BindingResult result, Model model) {
        if (result.hasErrors() || Objects.isNull(vacancy.getTitle()) || vacancy.getTitle().isEmpty()) {
            List<Technology> technologyList = technologyService.getAll();
            model.addAttribute("technologyList", technologyList);
            model.addAttribute("page", "vacancy/add");
            return "page";
        } else {
            vacancyService.create(vacancy);
            return "redirect:/vacancy/list";
        }
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") long id, Model model) {
        model.addAttribute("item", vacancyService.get(id));
        model.addAttribute("page", "vacancy/edit");
        return "page";
    }

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable("id") long id,
            @ModelAttribute @Valid Vacancy vacancy,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            vacancy.setId(id);
            model.addAttribute("page", "vacancy/edit");
            return "page";
        }

        vacancyService.save(vacancy);
        return "redirect:/vacancy/list";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable("id") long id, Model model) {
        vacancyService.remove(id);
        return "redirect:/vacancy/list";
    }

    @PostMapping("/restore/{id}")
    public String restore(@PathVariable("id") long id, Model model) {
        vacancyService.restore(id);
        return "redirect:/vacancy/list";
    }
}
