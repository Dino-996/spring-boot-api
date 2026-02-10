package it.example.demo.persistence;

import it.example.demo.model.Utente;
import it.example.demo.repository.UtenteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class H2DatabaseLoader implements CommandLineRunner {

    @Autowired
    private UtenteRepository utenteRepository;

    @Override
    public void run(String... args) throws Exception {

        utenteRepository.deleteAll();
        
        Utente marioRossi = new Utente("mario.rossi@gmail.com", "1234");
        utenteRepository.save(marioRossi);
        
        Utente giuseppeVerdi = new Utente("giuseppe.verdi@gmail.com", "giuseppe14");
        utenteRepository.save(giuseppeVerdi);
    }
}
