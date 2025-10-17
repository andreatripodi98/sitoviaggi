package andreapia.sitoviaggi.viaggi;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.UUID;

public interface ViaggioRepository extends JpaRepository<Viaggio, UUID> {}
