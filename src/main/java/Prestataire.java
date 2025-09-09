import lombok.Getter;
import lombok.Setter;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class Prestataire extends Travailleur {
    private List<TauxJournalierMoyen> historiqueTJM = new ArrayList<>();

    public Prestataire(int id, String nom, String prenom, String email, String telephone) {
        super(id, nom, prenom, email, telephone);
    }

    public void ajouterTJM(double valeur, String raison) {
        historiqueTJM.add(new TauxJournalierMoyen(valeur, Instant.now(), raison));
    }

    // Calcul le salaire entre deux dates
    public double calculerSalaire(Instant dateDebut, Instant dateFin) {
        long joursTravail = ChronoUnit.DAYS.between(dateDebut, dateFin);
        double tjm = getTJM(dateFin); // Utilise le TJM à la fin de la période pour simplifier
        return joursTravail * tjm;
    }

    // Méthode pour obtenir le TJM à un instant donné.
    public double getTJM(Instant t) {
        double valeurTJM = 0.0;
        for (TauxJournalierMoyen entree : historiqueTJM) {
            if (!entree.getDate().isAfter(t)) {
                valeurTJM = entree.getValeur();
            }
        }
        return valeurTJM;
    }
}