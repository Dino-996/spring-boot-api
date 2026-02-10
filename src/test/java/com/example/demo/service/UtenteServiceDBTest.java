package com.example.demo.service;

import it.example.demo.service.UtenteServiceDB;
import it.example.demo.model.Utente;
import it.example.demo.model.dto.UtenteInDTO;
import it.example.demo.model.dto.UtenteOutDTO;
import it.example.demo.repository.UtenteRepository;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class UtenteServiceDBTest {

    @Autowired
    private UtenteServiceDB utenteService;

    @Autowired
    private UtenteRepository utenteRepository;

    @BeforeEach
    void setUp() {
        utenteRepository.deleteAll();
    }

    @AfterEach
    void tearDown() {
        utenteRepository.deleteAll();
    }

    @Test
    void testTuttiGliUtenti() {
        
        List<UtenteOutDTO> risultato = utenteService.getAllUtenti();

        assertNotNull(risultato);
        assertTrue(risultato.isEmpty());
    }

    @Test
    void testRecuperaTuttiGliUtenti() {

        Utente utente1 = new Utente();
        utente1.setUsername("user1");
        utente1.setPassword("pass1");
        utenteRepository.save(utente1);

        Utente utente2 = new Utente();
        utente2.setUsername("user2");
        utente2.setPassword("pass2");
        utenteRepository.save(utente2);

        // Esecuzione
        List<UtenteOutDTO> risultato = utenteService.getAllUtenti();

        assertEquals(2, risultato.size());
    }

    @Test
    void testRecuperaUtente() {
        
        Utente utente = new Utente();
        utente.setUsername("testuser");
        utente.setPassword("testpass");
        Utente salvato = utenteRepository.save(utente);

        UtenteOutDTO risultato = utenteService.getUtente(salvato.getId());

        assertNotNull(risultato);
        assertEquals("testuser", risultato.getUsername());
        assertEquals("testpass", risultato.getPassword());
    }

    @Test
    void testRecuperaUtenteInesistente() {
        try {
            utenteService.getUtente(999L);
            fail("Dovrebbe lanciare un'eccezione");
        } catch (IllegalArgumentException e) {
            // Test passato
        }
    }

    @Test
    void testAggiungiUtente() {
        
        UtenteInDTO nuovoUtente = new UtenteInDTO();
        nuovoUtente.setUsername("newuser");
        nuovoUtente.setPassword("newpass");

        utenteService.addUtente(nuovoUtente);

        List<Utente> utenti = utenteRepository.findAll();
        assertEquals(1, utenti.size());
        assertEquals("newuser", utenti.get(0).getUsername());
    }

    @Test
    void testAggiornaUtente() {
        
        Utente utente = new Utente();
        utente.setUsername("olduser");
        utente.setPassword("oldpass");
        Utente salvato = utenteRepository.save(utente);

        UtenteInDTO datiAggiornamento = new UtenteInDTO();
        datiAggiornamento.setUsername("updateduser");
        datiAggiornamento.setPassword("updatedpass");

        utenteService.updateUtente(salvato.getId(), datiAggiornamento);

        Utente aggiornato = utenteRepository.findById(salvato.getId()).get();
        assertEquals("updateduser", aggiornato.getUsername());
        assertEquals("updatedpass", aggiornato.getPassword());
    }

    @Test
    void testAggiornaUtenteInesistente() {

        UtenteInDTO datiAggiornamento = new UtenteInDTO();
        datiAggiornamento.setUsername("user");
        datiAggiornamento.setPassword("pass");

        try {
            utenteService.updateUtente(999L, datiAggiornamento);
            fail("Dovrebbe lanciare un'eccezione");
        } catch (IllegalArgumentException e) {
            // Test passato
        }
    }

    @Test
    void testEliminaUtente() {

        Utente utente = new Utente();
        utente.setUsername("deleteuser");
        utente.setPassword("deletepass");
        Utente salvato = utenteRepository.save(utente);

        utenteService.deleteUtente(salvato.getId());

        boolean esiste = utenteRepository.existsById(salvato.getId());
        assertFalse(esiste);
    }

    @Test
    void testEliminaUtenteInesistente() {
        try {
            utenteService.deleteUtente(999L);
            fail("Dovrebbe lanciare un'eccezione");
        } catch (IllegalArgumentException e) {
            // Test passato
        }
    }
}
