package sn.isep.isepcash;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionBD {
    private final String url, utilisateur, motDePasse;

    public ConnexionBD(String url, String utilisateur, String motDePasse) {
        this.url = url; this.utilisateur = utilisateur; this.motDePasse = motDePasse;
    }

    public static ConnexionBD depuisFichier(String ressource) throws IOException {
        Properties p = new Properties();
        try (InputStream in = ConnexionBD.class.getClassLoader().getResourceAsStream(ressource)) {
            if (in == null) throw new IOException("Fichier introuvable : " + ressource);
            p.load(in);
        }
        String url = p.getProperty("db.url");
        String user = p.getProperty("db.user");
        String password = p.getProperty("db.password");
        if (url == null || user == null || password == null)
            throw new IOException("Paramètres db.url, db.user ou db.password manquants.");
        return new ConnexionBD(url, user, password);
    }

    public Connection ouvrir() throws SQLException {
        return DriverManager.getConnection(url, utilisateur, motDePasse);
    }
}
