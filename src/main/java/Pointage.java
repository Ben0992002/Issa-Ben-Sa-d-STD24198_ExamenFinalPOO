import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;
import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
public class Pointage {
    private LocalDate date;
    private String typeTravail; // Types: ENSEIGNEMENT, ADMINISTRATION, etc.
    private String label;
    private double quota; // C'est un nombre décimal 
}