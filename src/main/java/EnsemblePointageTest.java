import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.time.Instant;

public class EnsemblePointageTest {

    private EnsemblePointage ensemble;
    private Travailleur travailleur;

    @BeforeEach
    public void setup() {
        travailleur = new Salarie(1, "Doe", "John", "john.doe@email.com", "0123456789");
        ensemble = new EnsemblePointage(travailleur);
    }

    // Test pour la méthode `verifierPointage`
    @Test
    public void verifierPointage_QuotaTotalCorrect_RetourneTrue() {
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 1), "ENSEIGNEMENT", "Cours de POO", 0.5));
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 1), "ADMINISTRATION", "Réunion", 0.5));
        Assertions.assertTrue(ensemble.verifierPointage(LocalDate.of(2025, 1, 1)));
    }

    @Test
    public void verifierPointage_QuotaTotalIncorrect_RetourneFalse() {
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 2), "ENSEIGNEMENT", "Cours de POO", 0.3));
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 2), "ADMINISTRATION", "Réunion", 0.4));
        Assertions.assertFalse(ensemble.verifierPointage(LocalDate.of(2025, 1, 2)));
    }

    @Test
    public void verifierPointage_QuotaDepassantUn_LanceException() {
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 3), "ENSEIGNEMENT", "Cours de POO", 1.5));
        Assertions.assertThrows(IllegalArgumentException.class, () -> {
            ensemble.verifierPointage(LocalDate.of(2025, 1, 3));
        });
    }

    // Test pour la méthode `calculerJoursTravailles`
    @Test
    public void calculerJoursTravailles_AvecAbsence_CompteUniquementLesJoursTravail() {
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 4), "ENSEIGNEMENT", "Cours de POO", 0.5));
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 4), "ADMINISTRATION", "Réunion", 0.5));
        ensemble.ajouterPointage(new Pointage(LocalDate.of(2025, 1, 5), "ABS_PAYÉE", "Congé", 1.0));

        double joursTravail = ensemble.calculerJoursTravailles(LocalDate.of(2025, 1, 3), LocalDate.of(2025, 1, 6));
        Assertions.assertEquals(1.0, joursTravail);
    }
}
