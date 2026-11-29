package fr.atelier.absences.web;

import fr.atelier.absences.entity.Etudiant;
import fr.atelier.absences.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/etudiants")
public class EtudiantController {
    private final EtudiantService service;

    public EtudiantController(EtudiantService service) {
        this.service = service;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("elements", service.lister());
        return "etudiants";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("saisie", new Etudiant());
        return formulaire(null, model);
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("saisie", service.trouver(id));
        return formulaire(id, model);
    }

    @PostMapping({"", "/{id}/modifier"})
    public String enregistrer(@PathVariable(required = false) Long id,
                              @Valid @ModelAttribute("saisie") Etudiant saisie,
                              BindingResult erreurs, Model model, RedirectAttributes retour) {
        if (erreurs.hasErrors()) {
            return formulaire(id, model);
        }
        service.enregistrer(id, saisie);
        retour.addFlashAttribute("message", "Étudiant enregistré.");
        return "redirect:/etudiants";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes retour) {
        try {
            service.supprimer(id);
            retour.addFlashAttribute("message", "Étudiant supprimé.");
        } catch (DataIntegrityViolationException e) {
            retour.addFlashAttribute("erreur", "Supprimez d’abord les absences de cet étudiant.");
        }
        return "redirect:/etudiants";
    }

    private String formulaire(Long id, Model model) {
        model.addAttribute("id", id);
        return "etudiants-form";
    }
}
