package andreapia.sitoviaggi.dipendenti;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class DipendenteService {

    @Autowired
    private DipendenteRepository dipendenteRepository;

    public Dipendente salva(Dipendente dipendente) {
        return dipendenteRepository.save(dipendente);
    }

    public List<Dipendente> trovaTutti() {
        return dipendenteRepository.findAll();
    }

    public Optional<Dipendente> trovaPerId(UUID id) {
        return dipendenteRepository.findById(id);
    }


    public void eliminaPerId(UUID id) {
        dipendenteRepository.deleteById(id);
    }

    public Dipendente aggiorna(UUID id, Dipendente body) {
        Dipendente found = dipendenteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dipendente non trovato con ID: " + id));

        if (body.getUsername() != null) found.setUsername(body.getUsername());
        if (body.getNome() != null) found.setNome(body.getNome());
        if (body.getCognome() != null) found.setCognome(body.getCognome());
        if (body.getEmail() != null) found.setEmail(body.getEmail());

        return dipendenteRepository.save(found);
    }
}
