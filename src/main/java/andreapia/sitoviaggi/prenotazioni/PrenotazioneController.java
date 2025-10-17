package andreapia.sitoviaggi.prenotazioni;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/epitravel/prenotazioni")
public class PrenotazioneController {

    @Autowired
    private  PrenotazioneRepository prenotazioneRepository;
    @Autowired
    private PrenotazioneService prenotazioneService;

    @GetMapping
    public List<Prenotazione> findAll() {
        return prenotazioneService.findAll();
    }

    @GetMapping("/{id}")
    public Prenotazione findById(@PathVariable UUID id) {
        return prenotazioneService.findById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Prenotazione newPrenotazione(@RequestBody @Validated NewPrenotazioneDTO payload) {
        return prenotazioneService.newPrenotazione(payload);
    }

    @PutMapping("/{id}")
    public Prenotazione update(@PathVariable UUID id, @RequestBody Prenotazione body) {
        return prenotazioneService.update(id, body);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        prenotazioneService.delete(id);
    }
}

