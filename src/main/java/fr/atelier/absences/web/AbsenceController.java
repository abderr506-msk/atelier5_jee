package fr.atelier.absences.web;

import fr.atelier.absences.entity.Absence;
import fr.atelier.absences.service.AbsenceService;
import fr.atelier.absences.service.EtudiantService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/absences")
public class AbsenceController {
    private final AbsenceService service;
    private final EtudiantService etudiants;

    public AbsenceController(AbsenceService service, EtudiantService etudiants) {
        this.service = service;
        this.etudiants = etudiants;
    }

    @GetMapping
    public String liste(Model model) {
        model.addAttribute("elements", service.lister());
        model.addAttribute("sansEtudiants", etudiants.lister().isEmpty());
        return "absences";
    }

    @GetMapping("/nouveau")
    public String nouveau(Model model) {
        model.addAttribute("saisie", new Absence());
        return formulaire(null, model);
    }

    @GetMapping("/{id}/modifier")
    public String modifier(@PathVariable Long id, Model model) {
        model.addAttribute("saisie", service.trouver(id));
        return formulaire(id, model);
    }

    @PostMapping({"", "/{id}/modifier"})
    public String enregistrer(@PathVariable(required = false) Long id,
                              @Valid @ModelAttribute("saisie") Absence saisie,
                              BindingResult erreurs, Model model, RedirectAttributes retour) {
        if (erreurs.hasErrors()) {
            return formulaire(id, model);
        }
        service.enregistrer(id, saisie);
        retour.addFlashAttribute("message", "Absence enregistrée.");
        return "redirect:/absences";
    }

    @PostMapping("/{id}/supprimer")
    public String supprimer(@PathVariable Long id, RedirectAttributes retour) {
        service.supprimer(id);
        retour.addFlashAttribute("message", "Absence supprimée.");
        return "redirect:/absences";
    }

    private String formulaire(Long id, Model model) {
        model.addAttribute("id", id);
        model.addAttribute("etudiants", etudiants.lister());
        return "absences-form";
    }
}
