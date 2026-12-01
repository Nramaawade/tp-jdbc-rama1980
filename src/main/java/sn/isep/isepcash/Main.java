package sn.isep.isepcash;
import java.sql.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        try {
            ConnexionBD bd = ConnexionBD.depuisFichier("db.properties");
            try (Connection cx = bd.ouvrir()) {
                var meta = cx.getMetaData();
                System.out.println("Connecte a " + meta.getDatabaseProductName() + " "
                        + meta.getDatabaseProductVersion());
            }
            GestionComptes g = new GestionComptes(bd);

            System.out.println("\\n=== PARTIE 3 : CREATE TABLE ===");
            g.creerTable();
            afficherColonnes(g.colonnes());

            System.out.println("\\n=== PARTIE 4 : INSERT ===");
            Compte[] donnees = {
                new Compte("771234567", "Awa Diop", "STD", 200000),
                new Compte("781112233", "Moussa Fall", "PRM", 300000),
                new Compte("701234500", "Fatou Sarr", "MAR", 15000),
                new Compte("761010101", "Ibrahima Ndiaye", "STD", 0),
                new Compte("751112222", "Khady Ba", "PRM", 0),
                new Compte("771234567", "Doublon", "STD", 0)
            };
            for (Compte c : donnees) System.out.println(g.ajouter(c));

            System.out.println("\\n=== PARTIE 5 : SELECT ===");
            afficherComptes(g.lister());
            System.out.println("Recherche 781112233 : " + g.trouver("781112233"));
            System.out.println("Recherche 700000000 : " + g.trouver("700000000"));
            System.out.println("Comptes STD :");
            afficherComptes(g.listerParType("STD"));
            System.out.println("Solde >= 100000 :");
            afficherComptes(g.soldeAuMoins(100000));
            for (Map.Entry<String, long[]> e : g.statistiquesParType().entrySet())
                System.out.println(e.getKey() + " : " + e.getValue()[0]
                        + " compte(s), " + e.getValue()[1] + " FCFA");

            System.out.println("\\n=== PARTIE 6 : UPDATE ===");
            System.out.println("Depot sur 761010101 : " + g.deposer("761010101", 50000) + " ligne(s)");
            System.out.println("Depot sur 700000000 : " + g.deposer("700000000", 50000) + " ligne(s)");
            System.out.println("Nouveau titulaire : "
                    + g.changerTitulaire("701234500", "Fatou Sarr Diallo") + " ligne(s)");
            System.out.println("Bonus PRM : " + g.bonusParType("PRM", 1000) + " ligne(s)");
            afficherComptes(g.lister());

            System.out.println("\\n=== PARTIE 7 : DELETE ===");
            System.out.println("Suppression 751112222 : " + g.supprimer("751112222") + " ligne(s)");
            System.out.println("Suppression 751112222 : " + g.supprimer("751112222") + " ligne(s)");
            g.deposer("701234500", -15000);
            System.out.println("Soldes nuls supprimes : " + g.supprimerSoldesNuls());
            afficherComptes(g.lister());

            System.out.println("\\n=== PARTIE 8 : ALTER TABLE ===");
            g.ajouterColonne("email VARCHAR(100)");
            g.ajouterColonne("ville VARCHAR(40) NOT NULL DEFAULT 'Dakar'");
            g.modifierColonne("titulaire VARCHAR(120) NOT NULL");
            g.renommerColonne("email", "courriel");
            afficherColonnes(g.colonnes());

            try (Connection cx = bd.ouvrir(); Statement st = cx.createStatement()) {
                st.executeUpdate("UPDATE compte SET courriel='awa.diop@isep.sn', ville='Thies' "
                        + "WHERE numero='771234567'");
                try (ResultSet rs = st.executeQuery(
                        "SELECT numero, titulaire, ville, courriel FROM compte ORDER BY numero")) {
                    while (rs.next()) System.out.println(rs.getString("numero") + " "
                            + rs.getString("titulaire") + " " + rs.getString("ville") + " "
                            + rs.getString("courriel"));
                }
            }
            g.supprimerColonne("courriel");
            System.out.println("Apres DROP COLUMN :");
            afficherColonnes(g.colonnes());
            afficherComptes(g.lister());
            System.out.println("\\n=== TP TERMINE ===");
        } catch (Exception e) {
            System.err.println("Erreur : " + e.getMessage());
            System.err.println("Vérifiez MySQL, la base isepcash et l'utilisateur isep.");
            e.printStackTrace();
        }
    }

    private static void afficherColonnes(List<String> colonnes) {
        for (String c : colonnes) System.out.println(c);
    }
    private static void afficherComptes(List<Compte> comptes) {
        for (Compte c : comptes) System.out.println(c);
    }
}
