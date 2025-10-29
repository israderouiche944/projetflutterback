package com.example.applicationflutter.Services;

import com.example.applicationflutter.Entities.Utilisateur;
import com.example.applicationflutter.Repositories.UtlisateurRepositorie;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class UtlisateurService {

    @Autowired
    private UtlisateurRepositorie utilisateurRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // ✅ Inscription avec 1 mois gratuit
    public Utilisateur enregistrerUtilisateur(Utilisateur utilisateur) {
        utilisateur.setMotDePasse(passwordEncoder.encode(utilisateur.getMotDePasse()));
        utilisateur.setDateInscription(LocalDate.now());
        utilisateur.setDateExpiration(LocalDate.now().plusMonths(1));
        utilisateur.setAbonnementActif(true);
        return utilisateurRepository.save(utilisateur);
    }

    // 🔐 Connexion avec vérification de l’abonnement
    public Utilisateur connecterUtilisateur(String email, String motDePasse) {
        Utilisateur utilisateur = utilisateurRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));

        if (passwordEncoder.matches(motDePasse, utilisateur.getMotDePasse())) {
            if (LocalDate.now().isAfter(utilisateur.getDateExpiration())) {
                utilisateur.setAbonnementActif(false);
                utilisateurRepository.save(utilisateur);
                throw new RuntimeException("Abonnement expiré. Veuillez renouveler votre paiement.");
            }
            return utilisateur;
        } else {
            throw new RuntimeException("Mot de passe incorrect");
        }
    }

    // 💳 Renouvellement d'abonnement
    public Utilisateur renouvelerAbonnement(int userId) {
        Utilisateur utilisateur = utilisateurRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        utilisateur.setDateExpiration(LocalDate.now().plusMonths(1));
        utilisateur.setAbonnementActif(true);
        return utilisateurRepository.save(utilisateur);
    }

    public List<Utilisateur> getAllUtilisateurs() {
        return utilisateurRepository.findAll();
    }

    public void supprimerUtilisateur(int id) {
        utilisateurRepository.deleteById(id);
    }
}
