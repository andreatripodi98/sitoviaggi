package andreapia.sitoviaggi.viaggi;

import andreapia.sitoviaggi.viaggi.StatoViaggio;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Viaggio {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    private String destinazione;
    private LocalDate data;


    private StatoViaggio stato;
}
