package ma.estore.gestionstock.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import ma.estore.gestionstock.model.Produit;

public class ProduitDAOImpl implements ProduitDAO {

    @Override
    public Produit findById(Connection conn, int id) throws Exception {
        String sql = "SELECT id, reference, designation, prix_unitaire, quantite_stock, seuil_alerte, categorie_id FROM produit WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapProduit(rs);
                }
                return null;
            }
        }
    }

    @Override
    public List<Produit> findAll() throws Exception {
        String sql = "SELECT id, reference, designation, prix_unitaire, quantite_stock, seuil_alerte, categorie_id FROM produit ORDER BY id DESC";
        List<Produit> produits = new ArrayList<>();
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                produits.add(mapProduit(rs));
            }
        }
        return produits;
    }

    @Override
    public void updateStock(Connection conn, int id, int nouveauStock) throws Exception {
        String sql = "UPDATE produit SET quantite_stock = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, nouveauStock);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    @Override
    public int countByCategorie(int categorieId) throws Exception {
        String sql = "SELECT COUNT(*) FROM produit WHERE categorie_id = ?";
        try (Connection conn = ConnexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categorieId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
                return 0;
            }
        }
    }

    private Produit mapProduit(ResultSet rs) throws Exception {
        Produit p = new Produit();
        p.setId(rs.getInt("id"));
        p.setReference(rs.getString("reference"));
        p.setDesignation(rs.getString("designation"));
        p.setPrixUnitaire(rs.getDouble("prix_unitaire"));
        p.setQuantiteStock(rs.getInt("quantite_stock"));
        p.setSeuilAlerte(rs.getInt("seuil_alerte"));
        p.setCategorieId(rs.getInt("categorie_id"));
        return p;
    }
}
