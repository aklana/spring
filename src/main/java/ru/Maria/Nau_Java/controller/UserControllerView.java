package ru.Maria.Nau_Java.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.Maria.Nau_Java.repository.UserRepository;

@Controller
@RequestMapping("/view/users")
public class UserControllerView {

    private final UserRepository userRepository;

    public UserControllerView(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping
    public String userListView(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "users";
    }
}