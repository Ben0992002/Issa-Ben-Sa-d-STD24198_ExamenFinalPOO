import lombok.Getter;
import lombok.Setter;
import lombok.AllArgsConstructor;

// Lombok nous génère automatiquement les getters et setters
@Getter
@Setter
// Génère un constructeur avec tous les attributs en paramètres
@AllArgsConstructor
public abstract class Travailleur {
    private int id;
    private String nom;
    private String prenom;
    private String email;
    private String telephone;
}