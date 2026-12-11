package ma.estore.gestionstock.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import ma.estore.gestionstock.model.Categorie;

public class CategorieDAO {

    public List<Categorie> findAll() throws SQLException {
        List<Categorie> categories = new ArrayList<>();
        String sql = "SELECT id, nom, description FROM categorie ORDER BY id ASC";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Categorie c = new Categorie();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setDescription(rs.getString("description"));
                categories.add(c);
            }
        }
        return categories;
    }

    public Categorie findById(int id) throws SQLException {
        String sql = "SELECT id, nom, description FROM categorie WHERE id = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Categorie(
                            rs.getInt("id"),
                            rs.getString("nom"),
                            rs.getString("description")
                    );
                }
            }
        }
        return null;
    }

    public boolean insert(Categorie categorie) throws SQLException {
        String sql = "INSERT INTO categorie (nom, description) VALUES (?, ?)";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categorie.getNom());
            ps.setString(2, categorie.getDescription());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Categorie categorie) throws SQLException {
        String sql = "UPDATE categorie SET nom = ?, description = ? WHERE id = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, categorie.getNom());
            ps.setString(2, categorie.getDescription());
            ps.setInt(3, categorie.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM categorie WHERE id = ?";

        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }
}
