package com.example.applicationflutter.Controllers;


import com.example.applicationflutter.Entities.Utilisateur;
import com.example.applicationflutter.Services.UtlisateurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
@CrossOrigin(origins = "*") // autorise les requêtes depuis Flutter
public class UtlisateurController {

    @Autowired
    private UtlisateurService utilisateurService;

    // 🧾 Inscription
    @PostMapping("/inscription")
    public Utilisateur inscription(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.enregistrerUtilisateur(utilisateur);
    }

    // 🔐 Connexion
    @PostMapping("/connexion")
    public Utilisateur connexion(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.connecterUtilisateur(
                utilisateur.getEmail(),
                utilisateur.getMotDePasse()
        );
    }

    // 💳 Renouveler abonnement
    @PostMapping("/{id}/renouveler")
    public Utilisateur renouveler(@PathVariable int id) {
        return utilisateurService.renouvelerAbonnement(id);
    }

    // 👥 Liste des utilisateurs
    @GetMapping
    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurService.getAllUtilisateurs();
    }

    // ❌ Supprimer un utilisateur
    @DeleteMapping("/{id}")
    public void supprimerUtilisateur(@PathVariable int id) {
        utilisateurService.supprimerUtilisateur(id);
    }
}
