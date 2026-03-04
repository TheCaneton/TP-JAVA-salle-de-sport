import java.time.LocalDate;
import java.time.LocalDateTime;

public class Main {

    public static void main(String[] args) {

        SalleDeSport salle = new SalleDeSport();

        Prestation sauna = new Prestation("SAUNA", "Accès Sauna", 5);
        Prestation coach = new Prestation("COACH", "Coaching", 25);
        Prestation serviette = new Prestation("SERVIETTE", "Location Serviette", 2);

        Seance s1 = new Seance(1, "BodyPump", LocalDateTime.now().plusDays(2), 20);
        Seance s2 = new Seance(2, "Yoga", LocalDateTime.now().plusDays(5), 15);
        Seance s3 = new Seance(3, "CrossFit", LocalDateTime.now().minusDays(1), 10);

        salle.ajouterSeance(s1);
        salle.ajouterSeance(s2);
        salle.ajouterSeance(s3);

        Abonnement basic = new AbonnementBasic("B001", LocalDate.now(), 6, 30);
        Abonnement premium = new AbonnementPremium("P001", LocalDate.now(), 12, 50, 5);

        Adherent a1 = new Adherent(1, "Alice", basic);
        Adherent a2 = new Adherent(2, "Bob", premium);

        salle.ajouterAdherent(a1);
        salle.ajouterAdherent(a2);

        Reservation r1 = a1.reserver(s1);
        r1.ajouterPrestation(serviette);

        Reservation r2 = a2.reserver(s2);
        r2.ajouterPrestation(sauna);
        r2.ajouterPrestation(coach);

        Reservation r3 = a2.reserver(s3);
        r3.annuler();

        System.out.println("=== Adhérents ===");
        System.out.println(a1);
        System.out.println(a2);

        System.out.println("\n=== Réservations futures Bob ===");
        for (Reservation r : a2.reservationsFutures()) {
            System.out.println(r);
        }

        System.out.println("\n=== Adhérents avec sauna ===");
        for (Adherent a : salle.adherentsAvecSauna()) {
            System.out.println(a);
        }

        System.out.println("\nChiffre d'affaires prestations : "
                + salle.chiffreAffairesPrestations() + "€");
    }
}