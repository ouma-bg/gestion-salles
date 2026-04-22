package com.example.service;

import com.example.model.Utilisateur;
import org.junit.*;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class UtilisateurServiceTest {

    private EntityManagerFactory emf;
    private UtilisateurService service;

    @Before
    public void setUp() {
        emf = Persistence.createEntityManagerFactory("gestion-salles");
        service = new UtilisateurService(emf);
    }

    @After
    public void tearDown() {
        if (emf != null && emf.isOpen()) emf.close();
    }

    @Test
    public void testCrudOperations() {
        // Create
        Utilisateur u = new Utilisateur("Test", "User", "test.user@example.com");
        u.setDateNaissance(LocalDate.of(1990, 1, 1));
        u.setTelephone("+33612345678");
        Utilisateur saved = service.save(u);
        assertNotNull(saved.getId());

        // Read
        Optional<Utilisateur> found = service.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test", found.get().getNom());

        // Update
        Utilisateur toUpdate = found.get();
        toUpdate.setNom("Updated");
        service.update(toUpdate);
        assertEquals("Updated", service.findById(saved.getId()).get().getNom());

        // Delete
        service.delete(service.findById(saved.getId()).get());
        assertFalse(service.findById(saved.getId()).isPresent());
    }

    @Test
    public void testFindByEmail() {
        Utilisateur u = new Utilisateur("Email", "Test", "email.test@example.com");
        service.save(u);

        Optional<Utilisateur> found = service.findByEmail("email.test@example.com");
        assertTrue(found.isPresent());
        assertEquals("Email", found.get().getNom());

        assertFalse(service.findByEmail("nonexistent@example.com").isPresent());

        service.delete(found.get());
    }

    @Test
    public void testFindAll() {
        Utilisateur u1 = new Utilisateur("User", "One", "user.one@example.com");
        Utilisateur u2 = new Utilisateur("User", "Two", "user.two@example.com");
        service.save(u1);
        service.save(u2);

        List<Utilisateur> list = service.findAll();
        assertTrue(list.size() >= 2);

        service.delete(u1);
        service.delete(u2);
    }
}
