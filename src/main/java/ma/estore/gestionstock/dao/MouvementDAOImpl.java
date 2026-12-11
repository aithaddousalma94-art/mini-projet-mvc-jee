package ma.estore.gestionstock.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.Timestamp;
import java.time.Instant;
import ma.estore.gestionstock.model.Mouvement;

public class MouvementDAOImpl implements MouvementDAO {

    @Override
    public void insert(Connection conn, Mouvement mouvement) throws Exception {
        // Adapte les noms des colonnes selon la table SQL de ta partenaire (ex: produit_id, type_mouvement, quantite, date_mouvement)
        String sql = "INSERT INTO mouvement (produit_id, type_mouvement, quantite, date_mouvement) VALUES (?, ?, ?, ?)";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, mouvement.getProduitId());
            ps.setString(2, mouvement.getTypeMouvement()); // Remplace par getType() si ton getter s'appelle getType()
            ps.setInt(3, mouvement.getQuantite());
            ps.setTimestamp(4, Timestamp.from(Instant.now()));
            ps.executeUpdate();
        }
        // Attention : on ne fait ni commit() ni conn.close() ici, car StockService gère la transaction.
    }
}