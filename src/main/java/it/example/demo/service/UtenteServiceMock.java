package it.example.demo.service;

import it.example.demo.model.Utente;
import it.example.demo.model.dto.UtenteInDTO;
import it.example.demo.model.dto.UtenteOutDTO;
import java.util.ArrayList;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UtenteServiceMock implements IUtenteService {
    
    private final List<Utente> utentiMock = new ArrayList<>();
    
    public UtenteServiceMock() {
        Utente marioRossi = new Utente("mario.rossi@gmail.com", "1234");
        marioRossi.setId(1L);
        
        Utente giuseppeVerdi = new Utente("giuseppe.verdi@gmail.com", "giuseppe14");
        giuseppeVerdi.setId(2L);
        
        utentiMock.add(marioRossi);
        utentiMock.add(giuseppeVerdi);
    }
    
    @Override
    public List<UtenteOutDTO> getAllUtenti() {
        
        List<UtenteOutDTO> utentiOutDTO = new ArrayList<>();
        for (Utente utente : this.utentiMock) {
            UtenteOutDTO utenteDTO = new UtenteOutDTO();
            utenteDTO.setUsername(utente.getUsername());
            utenteDTO.setPassword(utente.getPassword());
            utentiOutDTO.add(utenteDTO);
        }
        
        return utentiOutDTO;
    }
    
    @Override
    public UtenteOutDTO getUtente(Long id) {
        
        Utente utenteSelezionato = null;
        for (Utente utente : this.utentiMock) {
            if (utente.getId().equals(id)) {
                utenteSelezionato = utente;
            }
        }
        
        UtenteOutDTO utenteOutDTO = new UtenteOutDTO();
        if (utenteSelezionato == null) {
            throw new IllegalArgumentException("Utente non trovato!");
        } else {
            utenteOutDTO.setUsername(utenteSelezionato.getUsername());
            utenteOutDTO.setPassword(utenteSelezionato.getPassword());
        }
        
        return utenteOutDTO;
    }
    
    @Override
    public void addUtente(UtenteInDTO utenteInDTO) {
        
        Utente utente = new Utente();
        utente.setId((long) (this.utentiMock.size() + 1));
        utente.setUsername(utenteInDTO.getUsername());
        utente.setPassword(utenteInDTO.getPassword());
        
        this.utentiMock.add(utente);
    }
    
    @Override
    public void updateUtente(Long id, UtenteInDTO utenteInDTO) {
        
        Utente utenteSelezionato = null;
        for (Utente utente : this.utentiMock) {
            if (utente.getId().equals(id)) {
                utenteSelezionato = utente;
            }
        }
        
        if (utenteSelezionato == null) {
            throw new IllegalArgumentException("Utente non trovato!");
        } else {
            utenteSelezionato.setUsername(utenteInDTO.getUsername());
            utenteSelezionato.setPassword(utenteInDTO.getPassword());
        }
    }
    
    @Override
    public void deleteUtente(Long id) {
        for (Utente utente : utentiMock) {
            if(utente.getId().equals(id)) {
                utentiMock.remove(utente);
            }
        }
    }
}
