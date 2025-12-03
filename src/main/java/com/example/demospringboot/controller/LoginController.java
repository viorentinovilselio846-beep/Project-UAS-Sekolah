package com.example.demospringboot.controller;

import com.example.demospringboot.entity.LoginForm;
import com.example.demospringboot.entity.User;
import com.example.demospringboot.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class LoginController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("loginForm", new LoginForm());
        return "login";
    }

    @PostMapping("/login/submit")
    public String submitLogin(@ModelAttribute LoginForm loginForm,
                              HttpSession session,
                              Model model) {

        User user = userService.findByUsername(loginForm.getUsername());

        if (user != null && user.getPassword().equals(loginForm.getPassword())) {
            session.setAttribute("user", user.getUsername());
            return "redirect:/menu";
        }

        model.addAttribute("errorMsg", "Username atau password salah!");
        return "login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
