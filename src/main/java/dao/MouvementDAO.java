package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import modele.Mouvement;

public class MouvementDAO {

    public List<Mouvement> findAll() throws SQLException {
        List<Mouvement> mouvements = new ArrayList<>();
        String sql = "SELECT id, type_mouvement, quantite, date_mouvement, motif, produit_id, utilisateur_id "
                   + "FROM mouvement ORDER BY date_mouvement DESC, id DESC";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                mouvements.add(mapResultSetToMouvement(rs));
            }
        }
        return mouvements;
    }

    public List<Mouvement> findByProduitId(int produitId) throws SQLException {
        List<Mouvement> mouvements = new ArrayList<>();
        String sql = "SELECT id, type_mouvement, quantite, date_mouvement, motif, produit_id, utilisateur_id "
                   + "FROM mouvement WHERE produit_id = ? ORDER BY date_mouvement DESC, id DESC";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, produitId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    mouvements.add(mapResultSetToMouvement(rs));
                }
            }
        }
        return mouvements;
    }

    public boolean insert(Mouvement mouvement) throws SQLException {
        String sql = "INSERT INTO mouvement (type_mouvement, quantite, date_mouvement, motif, produit_id, utilisateur_id) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConnexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, mouvement.getTypeMouvement());
            ps.setInt(2, mouvement.getQuantite());

            if (mouvement.getDateMouvement() != null) {
                ps.setTimestamp(3, Timestamp.valueOf(mouvement.getDateMouvement()));
            } else {
                ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(4, mouvement.getMotif());
            ps.setInt(5, mouvement.getProduitId());

            if (mouvement.getUtilisateurId() != null && mouvement.getUtilisateurId() > 0) {
                ps.setInt(6, mouvement.getUtilisateurId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            return ps.executeUpdate() > 0;
        }
    }

    private Mouvement mapResultSetToMouvement(ResultSet rs) throws SQLException {
        Mouvement m = new Mouvement();
        m.setId(rs.getInt("id"));
        m.setTypeMouvement(rs.getString("type_mouvement"));
        m.setQuantite(rs.getInt("quantite"));

        Timestamp ts = rs.getTimestamp("date_mouvement");
        if (ts != null) {
            m.setDateMouvement(ts.toLocalDateTime());
        }

        m.setMotif(rs.getString("motif"));
        m.setProduitId(rs.getInt("produit_id"));

        int userId = rs.getInt("utilisateur_id");
        if (!rs.wasNull()) {
            m.setUtilisateurId(userId);
        } else {
            m.setUtilisateurId(null);
        }

        return m;
    }
}
