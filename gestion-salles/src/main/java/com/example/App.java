package com.example;

import com.example.model.Salle;
import com.example.model.Utilisateur;
import com.example.service.SalleService;
import com.example.service.UtilisateurService;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class App {

    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("gestion-salles");
        UtilisateurService utilisateurService = new UtilisateurService(emf);
        SalleService salleService = new SalleService(emf);

        try {
            System.out.println("\n=== Test CRUD Utilisateur ===");
            testCrudUtilisateur(utilisateurService);

            System.out.println("\n=== Test CRUD Salle ===");
            testCrudSalle(salleService);
        } finally {
            emf.close();
        }
    }

    private static void testCrudUtilisateur(UtilisateurService service) {
        // ── CREATE ──────────────────────────────────────────────
        System.out.println("\n📝 Création d'utilisateurs...");
        Utilisateur u1 = new Utilisateur("Dupont", "Jean", "jean.dupont@example.com");
        u1.setDateNaissance(LocalDate.of(1985, 5, 15));
        u1.setTelephone("+33612345678");

        Utilisateur u2 = new Utilisateur("Martin", "Sophie", "sophie.martin@example.com");
        u2.setDateNaissance(LocalDate.of(1990, 10, 20));
        u2.setTelephone("+33687654321");

        service.save(u1);
        service.save(u2);

        // ── READ ─────────────────────────────────────────────────
        System.out.println("\n📋 Lecture de tous les utilisateurs :");
        service.findAll().forEach(System.out::println);

        System.out.println("\n🔍 Recherche par ID=1 :");
        Optional<Utilisateur> opt = service.findById(1L);
        opt.ifPresent(System.out::println);

        System.out.println("\n📧 Recherche par email :");
        service.findByEmail("sophie.martin@example.com").ifPresent(System.out::println);

        // ── UPDATE ───────────────────────────────────────────────
        System.out.println("\n✏️  Mise à jour du téléphone :");
        opt.ifPresent(u -> {
            u.setTelephone("+33699887766");
            service.update(u);
            System.out.println("Mis à jour : " + u);
        });

        // ── DELETE ───────────────────────────────────────────────
        System.out.println("\n🗑️  Suppression utilisateur ID=2 :");
        service.deleteById(2L);
        System.out.println("Après suppression :");
        service.findAll().forEach(System.out::println);
    }

    private static void testCrudSalle(SalleService service) {
        // ── CREATE ──────────────────────────────────────────────
        System.out.println("\n📝 Création de salles...");
        Salle s1 = new Salle("Salle A101", 30);
        s1.setDescription("Salle de réunion équipée d'un projecteur");
        s1.setEtage(1);

        Salle s2 = new Salle("Amphithéâtre B201", 150);
        s2.setDescription("Grand amphithéâtre pour conférences");
        s2.setEtage(2);

        Salle s3 = new Salle("Salle C305", 10);
        s3.setDescription("Petite salle pour entretiens");
        s3.setEtage(3);
        s3.setDisponible(false);

        service.save(s1);
        service.save(s2);
        service.save(s3);

        // ── READ ─────────────────────────────────────────────────
        System.out.println("\n📋 Toutes les salles :");
        service.findAll().forEach(System.out::println);

        System.out.println("\n✅ Salles disponibles :");
        service.findByDisponible(true).forEach(System.out::println);

        System.out.println("\n🏛️  Salles capacité ≥ 50 :");
        service.findByCapaciteMinimum(50).forEach(System.out::println);

        // ── UPDATE ───────────────────────────────────────────────
        System.out.println("\n✏️  Mise à jour capacité salle ID=2 :");
        service.findById(2L).ifPresent(s -> {
            s.setCapacite(200);
            service.update(s);
            System.out.println("Mis à jour : " + s);
        });

        // ── DELETE ───────────────────────────────────────────────
        System.out.println("\n🗑️  Suppression salle ID=3 :");
        service.deleteById(3L);
        System.out.println("Après suppression :");
        service.findAll().forEach(System.out::println);
    }
}
