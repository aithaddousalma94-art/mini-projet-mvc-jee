package dao;

import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConnexionBD {
    private static final Properties PROPS = new Properties();

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            try (InputStream input = ConnexionBD.class.getClassLoader()
                    .getResourceAsStream("db.properties")) {
                if (input == null) {
                    throw new IllegalStateException(
                            "Fichier db.properties introuvable dans src/main/resources");
                }
                PROPS.load(input);
            }
        } catch (ClassNotFoundException | IOException e) {
            throw new ExceptionInInitializerError("Erreur initialisation ConnexionBD : " + e.getMessage());
        }
    }

    private ConnexionBD() {
    }

    public static Connection getConnection() throws SQLException {
        String url = PROPS.getProperty("db.url");
        String user = PROPS.getProperty("db.user");
        String password = PROPS.getProperty("db.password");
        return DriverManager.getConnection(url, user, password);
    }
}
