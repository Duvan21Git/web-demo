package com.clase6.web_demo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class SaludoController {

    @GetMapping("/")
    public String getMethodName() {
        return "index";
    }

    @PostMapping(value = "saludo")
    public String postMethodName(@RequestParam String name, Model model) {

        model.addAttribute("name", name);
        return "response";
    }

}