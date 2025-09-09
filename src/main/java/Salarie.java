// Contenu du fichier Salarie.java
import lombok.Getter;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;
import java.time.Instant;

@Getter
@Setter
public class Salarie extends Travailleur {
    private List<SalaireMensuel> historiqueSalaire = new ArrayList<>();

    public Salarie(int id, String nom, String prenom, String email, String telephone) {
        super(id, nom, prenom, email, telephone);
    }

    public void ajouterSalaire(double valeur, String raison) {
        historiqueSalaire.add(new SalaireMensuel(valeur, Instant.now(), raison));
    }
}