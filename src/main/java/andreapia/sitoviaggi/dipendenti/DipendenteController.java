package andreapia.sitoviaggi.dipendenti;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/epitravel/dipendenti")
public class DipendenteController {

    @Autowired
    private DipendenteRepository dipendenteRepository;
    @Autowired
    private DipendenteService dipendenteService;

    @GetMapping
    public List<Dipendente> findAll() {
        return dipendenteRepository.findAll();
    }

    @GetMapping("/{id}")
    public Dipendente findById(@PathVariable UUID id) {
        return dipendenteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dipendente non trovato"));
    }


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Dipendente create(@RequestBody Dipendente body) {
        return dipendenteRepository.save(body);
    }

    @PutMapping("/{id}")
    public Dipendente update(@PathVariable UUID id, @RequestBody Dipendente body) {
        Dipendente found = dipendenteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dipendente non trovato"));
        if (body.getUsername() != null) found.setUsername(body.getUsername());
        if (body.getNome() != null) found.setNome(body.getNome());
        if (body.getCognome() != null) found.setCognome(body.getCognome());
        if (body.getEmail() != null) found.setEmail(body.getEmail());
        return dipendenteRepository.save(found);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        Dipendente found = dipendenteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Dipendente non trovato"));
        dipendenteRepository.delete(found);
    }
}



