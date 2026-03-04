import java.util.ArrayList;
import java.util.List;

public class SalleDeSport {

    private List<Adherent> adherents = new ArrayList<>();
    private List<Seance> seances = new ArrayList<>();

    public void ajouterAdherent(Adherent a) {
        adherents.add(a);
    }

    public void ajouterSeance(Seance s) {
        seances.add(s);
    }

    public List<Seance> seancesDisponibles() {
        return seances;
    }

    public List<Adherent> adherentsAvecSauna() {
        List<Adherent> resultat = new ArrayList<>();
        for (Adherent a : adherents) {
            if (a.getAbonnement().permetAccesSauna()) {
                resultat.add(a);
            }
        }
        return resultat;
    }

    public double chiffreAffairesPrestations() {
        double total = 0;
        for (Adherent a : adherents) {
            total += a.depensesTotales();
        }
        return total;
    }

    public Adherent trouverAdherent(int id) {
        for (Adherent a : adherents) {
            if (a.getId() == id) {
                return a;
            }
        }
        throw new AdherentIntrouvableException("Adhérent ID " + id + " introuvable");
    }
}