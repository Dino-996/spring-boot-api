package it.example.demo.service;

import it.example.demo.model.Utente;
import it.example.demo.model.dto.UtenteInDTO;
import it.example.demo.model.dto.UtenteOutDTO;
import it.example.demo.repository.UtenteRepository;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UtenteServiceDB implements IUtenteService {

    @Autowired
    private UtenteRepository utenteRepository;

    @Override
    @Cacheable(value = "utenti", key = "'all'")
    public List<UtenteOutDTO> getAllUtenti() {
        log.info("Recupero tutti gli utenti dal database");
        List<UtenteOutDTO> utentiOutDTO = new ArrayList<>();
        for (Utente utente : this.utenteRepository.findAll()) {
            UtenteOutDTO utenteDTO = new UtenteOutDTO();
            utenteDTO.setUsername(utente.getUsername());
            utenteDTO.setPassword(utente.getPassword());
            utentiOutDTO.add(utenteDTO);
        }
        log.debug("Trovati {} utenti", utentiOutDTO.size());
        return utentiOutDTO;
    }

    @Override
    @Cacheable(value = "utenti", key = "#id")
    public UtenteOutDTO getUtente(Long id) {
        Optional<Utente> utenteSelezionato = utenteRepository.findById(id);
        UtenteOutDTO utenteOutDTO = new UtenteOutDTO();
        if (utenteSelezionato.isPresent()) {
            utenteOutDTO.setUsername(utenteSelezionato.get().getUsername());
            utenteOutDTO.setPassword(utenteSelezionato.get().getPassword());
            log.debug("Utente trovato: {}", utenteSelezionato.get().getUsername());
        } else {
            log.warn("Utente non trovato con id: {}", id);
            throw new IllegalArgumentException("Utente non trovato!");
        }
        return utenteOutDTO;
    }

    @Override
    @CacheEvict(value = "utenti", allEntries = true)
    public void addUtente(UtenteInDTO utenteInDTO) {
        log.info("Creazione nuovo utente: {}", utenteInDTO.getUsername());
        Utente utente = new Utente();
        utente.setUsername(utenteInDTO.getUsername());
        utente.setPassword(utenteInDTO.getPassword());
        this.utenteRepository.save(utente);
        log.info("Utente creato con successo");
    }

    @Override
    @CacheEvict(value = "utenti", allEntries = true)
    public void updateUtente(Long id, UtenteInDTO utenteInDTO) {
        log.info("Aggiornamento utente con id: {}", id);
        Optional<Utente> utenteSelezionato = utenteRepository.findById(id);
        if (utenteSelezionato.isPresent()) {
            log.debug("Utente trovato, procedo con l'aggiornamento");
            utenteSelezionato.get().setUsername(utenteInDTO.getUsername());
            utenteSelezionato.get().setPassword(utenteInDTO.getPassword());
            utenteRepository.save(utenteSelezionato.get());
            log.info("Utente aggiornato con successo");
        } else {
            log.error("Tentativo di aggiornamento utente inesistente con id: {}", id);
            throw new IllegalArgumentException("Utente non trovato!");
        }
    }

    @Override
    @CacheEvict(value = "utenti", allEntries = true)
    public void deleteUtente(Long id) {
        if (!utenteRepository.existsById(id)) {
            log.error("Tentativo di eliminazione utente inesistente con id: {}", id);
            throw new IllegalArgumentException("Utente non trovato con id: " + id);
        }
        this.utenteRepository.deleteById(id);
        log.info("Utente eliminato con successo");
    }
}
