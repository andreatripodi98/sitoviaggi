package andreapia.sitoviaggi.viaggi;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/viaggi")
public class ViaggioController {

    @Autowired
    private ViaggioRepository viaggioRepository;

    @GetMapping
    public List<Viaggio> findAll() {
        return viaggioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Viaggio findById(@PathVariable UUID id) {
        return viaggioRepository.findById(id).orElseThrow();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Viaggio create(@RequestBody Viaggio body) {
        return viaggioRepository.save(body);
    }

    @PutMapping("/{id}")
    public Viaggio update(@PathVariable UUID id, @RequestBody Viaggio body) {
        Viaggio found = viaggioRepository.findById(id).orElseThrow();
        found.setDestinazione(body.getDestinazione());
        found.setData(body.getData());
        found.setStato(body.getStato());
        return viaggioRepository.save(found);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable UUID id) {
        Viaggio found = viaggioRepository.findById(id).orElseThrow();
        viaggioRepository.delete(found);
    }
}
