package it.example.demo.controller;

import it.example.demo.model.dto.UtenteInDTO;
import it.example.demo.model.dto.UtenteOutDTO;
import it.example.demo.service.UtenteServiceDB;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.PostConstruct;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/utenti")
@Tag(name = "Utenti", description = "API per la gestione degli utenti")
public class UtenteController {
    
    @Autowired
    private UtenteServiceDB utenteService; // BD - Mock

    @GetMapping
    @Operation(summary = "Recupera tutti gli utenti", description = "Restituisce la lista completa degli utenti")
    public List<UtenteOutDTO> getAllUtenti() {
        return utenteService.getAllUtenti();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Recupera un utente per ID")
    public UtenteOutDTO getUtente(@PathVariable Long id) {
        return this.utenteService.getUtente(id);
    }

    @PostMapping
    @Operation(summary = "Crea un nuovo utente")
    public void addUtente(@Valid @RequestBody UtenteInDTO utenteInDTO) {
        this.utenteService.addUtente(utenteInDTO);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Aggiorna un utente esistente")
    public void updateUtente(@PathVariable Long id, @Valid @RequestBody UtenteInDTO utenteInDTO) {
        this.utenteService.updateUtente(id, utenteInDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Elimina un utente esistente")
    public void deleteUtente(@PathVariable Long id) {
        this.utenteService.deleteUtente(id);
    }
}
