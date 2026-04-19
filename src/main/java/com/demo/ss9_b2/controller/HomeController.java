package com.demo.ss9_b2.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.Scanner;

public class HomeController {
    @GetMapping("/home")
    public String homePage(@CookieValue(value = "guest_name", required = false, defaultValue = "Khách lạ") String guestName, Model model) {
        if (guestName.equals("Khách lạ")) {
            model.addAttribute("msg", "Chào khách lạ");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại");
        }
        return "home-page";
    }
}
