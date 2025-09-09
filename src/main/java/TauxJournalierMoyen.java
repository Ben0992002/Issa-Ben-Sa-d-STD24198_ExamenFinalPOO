import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import java.time.Instant;

@Getter
@Setter
@AllArgsConstructor
public class TauxJournalierMoyen {
    private double valeur;
    private Instant date;
    private String raison;
}