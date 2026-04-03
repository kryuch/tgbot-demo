package ru.irlix.partners.controller;

import lombok.RequiredArgsConstructor;
import org.keycloak.adapters.springsecurity.token.KeycloakAuthenticationToken;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import ru.irlix.partners.model.User;
import ru.irlix.partners.service.StateService;
import ru.irlix.partners.service.UserService;
import ru.irlix.partners.util.PageDataBuilder;

import javax.validation.Valid;
import java.security.Principal;
import java.util.Optional;

@Controller
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    private final StateService stateService;

    @GetMapping("/info")
    public ResponseEntity<String> getUserInfo(Principal principal) {
        KeycloakAuthenticationToken keycloakToken = (KeycloakAuthenticationToken) principal;
        String username = keycloakToken.getAccount().getKeycloakSecurityContext().getToken().getName();
        return ResponseEntity.ok(username);
    }

    @GetMapping("/list")
    public String getList(
            Model model,
            @RequestParam("page") Optional<Integer> page,
            @RequestParam("size") Optional<Integer> size,
            @RequestParam("sort") Optional<String> sort,
            @RequestParam("dir") Optional<String> dir
    ) {
        Page<User> users = userService.getAll(PageDataBuilder.createPage(page, size, sort, dir));
        model = PageDataBuilder.addPaginationToModel(model, users.getTotalPages());
        model.addAttribute("items", users);
        model.addAttribute("page", "user/list");
        return "page";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") long id, Model model) {
        model.addAttribute("user", userService.get(id));
        model.addAttribute("page", "user/edit");
        model.addAttribute("states", stateService.getAll());
        return "page";
    }

    @GetMapping("/{id}")
    public String showUser(@PathVariable("id") long id, Model model) {
        model.addAttribute("user", userService.get(id));
        model.addAttribute("page", "user/showUser");
        return "page";
    }

    @PostMapping("/update/{id}")
    public String update(
            @PathVariable("id") long id,
            @ModelAttribute @Valid User user,
            BindingResult result,
            Model model
    ) {
        if (result.hasErrors()) {
            user.setId(id);
            model.addAttribute("page", "user/edit");
            model.addAttribute("states", stateService.getAll());
            return "page";
        }

        user.setState(stateService.get(user.getState().getId()));
        userService.update(user);
        return "redirect:/user/list";
    }
}