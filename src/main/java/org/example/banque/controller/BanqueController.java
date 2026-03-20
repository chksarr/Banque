package org.example.banque.controller;



import org.example.banque.entity.Personne;
import org.example.banque.service.PersonneService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Controller
public class BanqueController {

    private final PersonneService personneService;

    public BanqueController(PersonneService personneService) {
        this.personneService = personneService;
    }

    @GetMapping("/index")
    public String index(Model model) {
        model.addAttribute("personnes", personneService.getAllPersonnes());
        model.addAttribute("personne", new Personne());
        return "index";
    }

    @PostMapping("/ajouter-personne")
    public String ajouterPersonne(@ModelAttribute Personne personne) {
        personneService.ajouterPersonne(personne);
        return "redirect:/index";
    }

    @PostMapping("/depot")
    public String depot(@RequestParam String numeroCompte,
                        @RequestParam BigDecimal montant,
                        Model model) {
        String message = personneService.depot(numeroCompte, montant);
        model.addAttribute("message", message);
        model.addAttribute("personnes", personneService.getAllPersonnes());
        model.addAttribute("personne", new Personne());
        return "index";
    }

    @PostMapping("/retrait")
    public String retrait(@RequestParam String numeroCompte,
                          @RequestParam BigDecimal montant,
                          Model model) {
        String message = personneService.retrait(numeroCompte, montant);
        model.addAttribute("message", message);
        model.addAttribute("personnes", personneService.getAllPersonnes());
        model.addAttribute("personne", new Personne());
        return "index";
    }

    @PostMapping("/virement")
    public String virement(@RequestParam String compteSource,
                           @RequestParam String compteDestination,
                           @RequestParam BigDecimal montant,
                           Model model) {
        String message = personneService.virement(compteSource, compteDestination, montant);
        model.addAttribute("message", message);
        model.addAttribute("personnes", personneService.getAllPersonnes());
        model.addAttribute("personne", new Personne());
        return "index";
    }
}
