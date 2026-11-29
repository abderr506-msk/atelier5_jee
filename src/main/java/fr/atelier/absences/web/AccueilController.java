package fr.atelier.absences.web;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AccueilController {
    @GetMapping("/")
    public String accueil() {
        return "redirect:/etudiants";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }
}
