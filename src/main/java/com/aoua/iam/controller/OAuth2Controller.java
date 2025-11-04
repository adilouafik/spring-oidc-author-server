package com.aoua.iam.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class OAuth2Controller {

    @GetMapping("/login/oauth2/code/client")
    public String clientCallback(@RequestParam("code") String code, Model model) {
        model.addAttribute("code", code);
        return "callback";
    }
}