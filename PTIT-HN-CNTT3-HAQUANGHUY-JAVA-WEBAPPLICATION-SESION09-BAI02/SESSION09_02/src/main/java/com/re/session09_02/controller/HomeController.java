package com.re.session09_02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            // Nếu người dùng không đăng nhập thì mặc định là "khách lạ" -> chứ không phải là giá trị null
            @CookieValue(value = "guest_name", defaultValue = "khách lạ") String guestName,
            Model model) {

        if (guestName.equals("Khách lạ")) {
            model.addAttribute("msg", "Chào khách lạ!");
        } else {
            model.addAttribute("msg", "Chào mừng " + guestName + " trở lại!");
        }

        return "home-page";
    }
}