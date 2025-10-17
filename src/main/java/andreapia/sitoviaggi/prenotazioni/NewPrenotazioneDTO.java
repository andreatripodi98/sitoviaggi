package andreapia.sitoviaggi.prenotazioni;

import java.time.LocalDate;
import java.util.UUID;

public record NewPrenotazioneDTO(
        UUID dipendenteId,
        UUID viaggioId,
        LocalDate dataRichiesta,
        String note
) {}

