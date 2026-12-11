package dao;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modele.Produit;

public class ProduitDAO {

    public List<Produit> findAll() throws SQLException {
        List<Produit> produits = new ArrayList<>();
        String sql = "SELECT id, code, nom, prix_unitaire, quantite_stock, seuil_alerte, categorie_id "
                   + "FROM produit ORDER BY id ASC";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                produits.add(mapResultSetToProduit(rs));
            }
        }
        return produits;
    }

    public Produit findById(int id) throws SQLException {
        String sql = "SELECT id, code, nom, prix_unitaire, quantite_stock, seuil_alerte, categorie_id "
                   + "FROM produit WHERE id = ?";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapResultSetToProduit(rs);
                }
            }
        }
        return null;
    }

    public boolean insert(Produit produit) throws SQLException {
        String sql = "INSERT INTO produit (code, nom, prix_unitaire, quantite_stock, seuil_alerte, categorie_id) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, produit.getCode());
            ps.setString(2, produit.getNom());
            ps.setBigDecimal(3, produit.getPrixUnitaire());
            ps.setInt(4, produit.getQuantiteStock());
            ps.setInt(5, produit.getSeuilAlerte());

            if (produit.getCategorieId() > 0) {
                ps.setInt(6, produit.getCategorieId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;
        }
    }

    public boolean update(Produit produit) throws SQLException {
        String sql = "UPDATE produit SET code = ?, nom = ?, prix_unitaire = ?, "
                   + "quantite_stock = ?, seuil_alerte = ?, categorie_id = ? WHERE id = ?";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, produit.getCode());
            ps.setString(2, produit.getNom());
            ps.setBigDecimal(3, produit.getPrixUnitaire());
            ps.setInt(4, produit.getQuantiteStock());
            ps.setInt(5, produit.getSeuilAlerte());

            if (produit.getCategorieId() > 0) {
                ps.setInt(6, produit.getCategorieId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.setInt(7, produit.getId());
            return ps.executeUpdate() > 0;
        }
    }

    public boolean updateQuantite(int produitId, int nouvelleQuantite) throws SQLException {
        String sql = "UPDATE produit SET quantite_stock = ? WHERE id = ?";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, nouvelleQuantite);
            ps.setInt(2, produitId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean delete(int id) throws SQLException {
        String sql = "DELETE FROM produit WHERE id = ?";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        }
    }

    private Produit mapResultSetToProduit(ResultSet rs) throws SQLException {
        Produit p = new Produit();
        p.setId(rs.getInt("id"));
        p.setCode(rs.getString("code"));
        p.setNom(rs.getString("nom"));

        BigDecimal prix = rs.getBigDecimal("prix_unitaire");
        p.setPrixUnitaire(prix != null ? prix : BigDecimal.ZERO);

        p.setQuantiteStock(rs.getInt("quantite_stock"));
        p.setSeuilAlerte(rs.getInt("seuil_alerte"));
        p.setCategorieId(rs.getInt("categorie_id"));
        return p;
    }
}
