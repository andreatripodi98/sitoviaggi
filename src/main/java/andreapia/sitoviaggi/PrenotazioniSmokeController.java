package andreapia.sitoviaggi;

import andreapia.sitoviaggi.prenotazioni.Prenotazione;
import andreapia.sitoviaggi.prenotazioni.PrenotazioneRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
class PrenotazioniSmokeController {

    private final PrenotazioneRepository repo;

    PrenotazioniSmokeController(PrenotazioneRepository repo) {
        this.repo = repo;
    }

    @GetMapping("/_smoke/prenotazioni")
    List<Prenotazione> all() {
        return repo.findAll();
    }
}
