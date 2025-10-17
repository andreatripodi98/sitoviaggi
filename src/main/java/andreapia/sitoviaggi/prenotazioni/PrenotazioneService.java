package andreapia.sitoviaggi.prenotazioni;

import andreapia.sitoviaggi.dipendenti.Dipendente;
import andreapia.sitoviaggi.dipendenti.DipendenteRepository;
import andreapia.sitoviaggi.viaggi.Viaggio;
import andreapia.sitoviaggi.viaggi.ViaggioRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class PrenotazioneService {

    @Autowired
    private PrenotazioneRepository prenotazioneRepository;
    @Autowired
    private DipendenteRepository dipendenteRepository;
    @Autowired
    private ViaggioRepository viaggioRepository;

    public List<Prenotazione> findAll() {
        return prenotazioneRepository.findAll();
    }

    public Prenotazione findById(UUID id) {
        return prenotazioneRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Prenotazione non trovata"));
    }

    public Prenotazione newPrenotazione(NewPrenotazioneDTO payload) {
        Dipendente dipendente = dipendenteRepository.findById(payload.dipendenteId())
                .orElseThrow(() -> new RuntimeException("Dipendente non trovato"));
        Viaggio viaggio = viaggioRepository.findById(payload.viaggioId())
                .orElseThrow(() -> new RuntimeException("Viaggio non trovato"));

        if (prenotazioneRepository.existsByDipendenteIdAndData(dipendente.getId(), payload.dataRichiesta())) {
            throw new RuntimeException("Il dipendente ha già una prenotazione per questa data");
        }

        Prenotazione p = new Prenotazione();
        p.setDipendente(dipendente);
        p.setViaggio(viaggio);
        p.setData(payload.dataRichiesta());
        p.setNote(payload.note());
        return prenotazioneRepository.save(p);
    }

    public Prenotazione update(UUID id, Prenotazione body) {
        Prenotazione found = findById(id);

        if (body.getDipendente() != null && body.getDipendente().getId() != null) {
            Dipendente d = dipendenteRepository.findById(body.getDipendente().getId())
                    .orElseThrow(() -> new RuntimeException("Dipendente non trovato"));
            found.setDipendente(d);
        }
        if (body.getViaggio() != null && body.getViaggio().getId() != null) {
            Viaggio v = viaggioRepository.findById(body.getViaggio().getId())
                    .orElseThrow(() -> new RuntimeException("Viaggio non trovato"));
            found.setViaggio(v);
        }
        if (body.getData() != null) {
            UUID dipId = found.getDipendente().getId();
            if (prenotazioneRepository.existsByDipendenteIdAndData(dipId, body.getData())
                    && !found.getData().equals(body.getData())) {
                throw new RuntimeException("Il dipendente ha già una prenotazione per questa data");
            }
            found.setData(body.getData());
        }
        if (body.getNote() != null) found.setNote(body.getNote());

        return prenotazioneRepository.save(found);
    }

    public void delete(UUID id) {
        Prenotazione found = findById(id);
        prenotazioneRepository.delete(found);
    }
}

