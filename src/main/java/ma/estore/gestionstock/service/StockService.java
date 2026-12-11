package ma.estore.gestionstock.service;

import java.sql.Connection;
import ma.estore.gestionstock.dao.ConnexionDB;
import ma.estore.gestionstock.dao.MouvementDAO;
import ma.estore.gestionstock.dao.MouvementDAOImpl;
import ma.estore.gestionstock.dao.ProduitDAO;
import ma.estore.gestionstock.dao.ProduitDAOImpl;
import ma.estore.gestionstock.model.Mouvement;
import ma.estore.gestionstock.model.Produit;

public class StockService {

    private final ProduitDAO produitDAO;
    private final MouvementDAO mouvementDAO;

    public StockService() {
        this.produitDAO = new ProduitDAOImpl();
        this.mouvementDAO = new MouvementDAOImpl();
    }

    public void enregistrerMouvement(Mouvement mouvement) throws Exception {
        if (mouvement == null) {
            throw new IllegalArgumentException("Le mouvement ne peut pas être nul.");
        }

        int quantite = mouvement.getQuantite();
        String type = mouvement.getTypeMouvement(); // Remplace par getType() si ton getter s'appelle getType()

        // Règle supplémentaire 1 : quantité strictement positive et type valide
        if (quantite <= 0) {
            throw new IllegalArgumentException("La quantité du mouvement doit être supérieure à 0.");
        }
        if (!"ENTREE".equalsIgnoreCase(type) && !"SORTIE".equalsIgnoreCase(type)) {
            throw new IllegalArgumentException("Type de mouvement invalide : " + type);
        }

        Connection conn = null;
        try {
            conn = ConnexionDB.getConnection();
            conn.setAutoCommit(false);

            // Règle supplémentaire 2 : vérifier que le produit existe
            Produit produit = produitDAO.findById(conn, mouvement.getProduitId());
            if (produit == null) {
                throw new IllegalArgumentException("Produit introuvable (ID = " + mouvement.getProduitId() + ").");
            }

            int stockActuel = produit.getQuantiteStock();
            int nouveauStock;

            if ("SORTIE".equalsIgnoreCase(type)) {
                // Règle obligatoire : refuser la sortie si le stock est insuffisant
                if (quantite > stockActuel) {
                    throw new IllegalStateException(
                        "Stock insuffisant pour la sortie (stock disponible : " + stockActuel + ", demandé : " + quantite + ")."
                    );
                }
                nouveauStock = stockActuel - quantite;
            } else {
                nouveauStock = stockActuel + quantite;
            }

            if (nouveauStock < 0) {
                throw new IllegalStateException("Le nouveau stock ne peut pas être négatif.");
            }

            // Opération 1 : insertion dans la table des mouvements
            mouvementDAO.insert(conn, mouvement);

            // Opération 2 : mise à jour du stock produit
            produitDAO.updateStock(conn, produit.getId(), nouveauStock);

            // Validation de la transaction multi-tables
            conn.commit();

        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (Exception rollbackEx) {
                    e.addSuppressed(rollbackEx);
                }
            }
            throw e;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (Exception closeEx) {
                    // Ignorer ou logger si besoin
                }
            }
        }
    }
}
