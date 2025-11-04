package com.aoua.iam.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class LogoutController {

    @PostMapping("/logout")
    public String logout(@AuthenticationPrincipal OAuth2User principal) {
        // La déconnexion est gérée par Spring Security
        return "redirect:/login?logout";
    }
}