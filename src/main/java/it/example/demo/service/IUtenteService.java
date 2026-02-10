package it.example.demo.service;

import it.example.demo.model.dto.UtenteInDTO;
import it.example.demo.model.dto.UtenteOutDTO;
import java.util.List;

public interface IUtenteService {

    public UtenteOutDTO getUtente(Long id);

    public List<UtenteOutDTO> getAllUtenti();

    public void addUtente(UtenteInDTO utenteInDTO);

    public void updateUtente(Long id, UtenteInDTO utente);

    public void deleteUtente(Long id);

}
