import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
public class EnsemblePointage {
    private Travailleur travailleur;
    private List<Pointage> pointages = new ArrayList<>();

    public EnsemblePointage(Travailleur travailleur) {
        this.travailleur = travailleur;
    }

    public void ajouterPointage(Pointage pointage) {
        pointages.add(pointage);
    }

    // Méthode 1: Vérifier un pointage pour une date donnée.
    public boolean verifierPointage(LocalDate date) {
        double totalQuota = pointages.stream()
                .filter(p -> p.getDate().equals(date))
                .mapToDouble(Pointage::getQuota)
                .sum();
        
        if (totalQuota == 1.0) {
            return true;
        }
        
        if (pointages.stream().anyMatch(p -> p.getQuota() > 1 || p.getQuota() <= 0)) {
            throw new IllegalArgumentException("Le quota ne doit pas dépasser 1 ou être inférieur ou égal à 0.");
        }
        
        return false;
    }

    // Méthode 2: Calculer le nombre de jours non-absences.
    public double calculerJoursTravailles(LocalDate dateDebut, LocalDate dateFin) {
        return pointages.stream()
                .filter(p -> p.getDate().isAfter(dateDebut) && p.getDate().isBefore(dateFin))
                .filter(p -> !p.getTypeTravail().startsWith("ABS_"))
                .map(Pointage::getQuota)
                .sum();
    }
}