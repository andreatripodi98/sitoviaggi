package andreapia.sitoviaggi.prenotazioni;

import andreapia.sitoviaggi.dipendenti.Dipendente;
import andreapia.sitoviaggi.dipendenti.DipendenteRepository;
import andreapia.sitoviaggi.viaggi.StatoViaggio;
import andreapia.sitoviaggi.viaggi.Viaggio;
import andreapia.sitoviaggi.viaggi.ViaggioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class PrenotazioneRunner implements CommandLineRunner {

    @Autowired
    private PrenotazioneRepository prenotazioneRepository;
    @Autowired
    private DipendenteRepository dipendenteRepository;
    @Autowired
    private ViaggioRepository viaggioRepository;

    @Override
    public void run(String... args) {
        Dipendente d = new Dipendente();
        d.setNome("Andrea");
        d.setCognome("Tripodi");
        d.setEmail("andrea.tripodi@gmail.com");
        d.setUsername("andrea.tripodi");
        dipendenteRepository.save(d);

        Viaggio v = new Viaggio();
        v.setDestinazione("Rio De Janeiro");
        v.setStato(StatoViaggio.IN_PROGRAMMA);
        v.setData(LocalDate.of(2025, 11, 10));
        viaggioRepository.save(v);

        Prenotazione p = new Prenotazione();
        p.setDipendente(d);
        p.setViaggio(v);
        p.setData(LocalDate.of(2025, 11, 10));
        p.setNote("Niente lenticchie e preparatemi dei costumi");
        prenotazioneRepository.save(p);

        System.out.println("Prenotazione creata per: " + d.getNome() + " verso: " + v.getDestinazione());
    }
}
