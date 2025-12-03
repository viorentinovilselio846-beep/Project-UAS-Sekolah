package com.example.demospringboot.controller;

import com.example.demospringboot.entity.User;
import com.example.demospringboot.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class UserController {

    @Autowired
    private UserService userService;

    @GetMapping("/registrasi")
    public String showRegisterForm(Model model) {
        model.addAttribute("registerForm", new User());
        return "registrasi";
    }

    @PostMapping("/registrasi/submit")
    public String registerUser(@ModelAttribute("registerForm") User user, Model model) {
        if (userService.findByUsername(user.getUsername()) != null) {
            model.addAttribute("errorMsg", "Username sudah digunakan!");
            return "registrasi";
        }

        userService.saveUser(user);
        return "redirect:/login";
    }
}
