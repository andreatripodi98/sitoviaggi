package andreapia.sitoviaggi.prenotazioni;

import andreapia.sitoviaggi.dipendenti.Dipendente;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.UUID;

public interface PrenotazioneRepository extends JpaRepository<Prenotazione, UUID> {
    boolean existsByDipendenteIdAndData(UUID dipendente, LocalDate data);
}
