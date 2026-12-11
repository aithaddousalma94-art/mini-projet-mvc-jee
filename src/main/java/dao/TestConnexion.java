package dao;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnexion {
    public static void main(String[] args) {
        try (Connection conn = ConnexionBD.getConnection()) {
            System.out.println("Connexion OK : " + (conn != null && !conn.isClosed()));
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

