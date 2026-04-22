package com.example.service;

import com.example.model.Salle;
import org.junit.*;

import javax.persistence.*;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;

public class SalleServiceTest {

    private EntityManagerFactory emf;
    private SalleService service;

    @Before
    public void setUp() {
        emf = Persistence.createEntityManagerFactory("gestion-salles");
        service = new SalleService(emf);
    }

    @After
    public void tearDown() {
        if (emf != null && emf.isOpen()) emf.close();
    }

    @Test
    public void testCrudOperations() {
        // Create
        Salle s = new Salle("Test Room", 20);
        s.setDescription("Test description");
        s.setEtage(1);
        Salle saved = service.save(s);
        assertNotNull(saved.getId());

        // Read
        Optional<Salle> found = service.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("Test Room", found.get().getNom());

        // Update
        Salle toUpdate = found.get();
        toUpdate.setCapacite(30);
        service.update(toUpdate);
        assertEquals(Integer.valueOf(30), service.findById(saved.getId()).get().getCapacite());

        // Delete
        service.delete(service.findById(saved.getId()).get());
        assertFalse(service.findById(saved.getId()).isPresent());
    }

    @Test
    public void testFindByDisponible() {
        Salle s1 = new Salle("Available Room", 20);   s1.setDisponible(true);
        Salle s2 = new Salle("Unavailable Room", 30);  s2.setDisponible(false);
        service.save(s1);
        service.save(s2);

        List<Salle> available = service.findByDisponible(true);
        assertTrue(available.stream().anyMatch(s -> s.getNom().equals("Available Room")));
        assertFalse(available.stream().anyMatch(s -> s.getNom().equals("Unavailable Room")));

        List<Salle> unavailable = service.findByDisponible(false);
        assertTrue(unavailable.stream().anyMatch(s -> s.getNom().equals("Unavailable Room")));

        service.delete(s1);
        service.delete(s2);
    }

    @Test
    public void testFindByCapaciteMinimum() {
        Salle s1 = new Salle("Small Room",  10);
        Salle s2 = new Salle("Medium Room", 50);
        Salle s3 = new Salle("Large Room",  100);
        service.save(s1);
        service.save(s2);
        service.save(s3);

        List<Salle> min50 = service.findByCapaciteMinimum(50);
        assertEquals(2, min50.stream()
            .filter(s -> s.getNom().equals("Medium Room") || s.getNom().equals("Large Room"))
            .count());

        List<Salle> min80 = service.findByCapaciteMinimum(80);
        assertEquals(1, min80.stream()
            .filter(s -> s.getNom().equals("Large Room"))
            .count());

        service.delete(s1);
        service.delete(s2);
        service.delete(s3);
    }
}
