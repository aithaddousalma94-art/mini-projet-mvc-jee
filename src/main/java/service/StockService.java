package service;

import dao.MouvementDAO;
import dao.ProduitDAO;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import modele.Mouvement;
import modele.Produit;

public class StockService {

    private final ProduitDAO produitDAO;
    private final MouvementDAO mouvementDAO;

    public StockService() {
        this.produitDAO = new ProduitDAO();
        this.mouvementDAO = new MouvementDAO();
    }

    public boolean enregistrerMouvement(Mouvement mouvement) throws SQLException {
        if (mouvement == null) {
            throw new IllegalArgumentException("الحركة غير صالحة.");
        }
        if (mouvement.getQuantite() <= 0) {
            throw new IllegalArgumentException("الكمية خاصها تكون أكبر من 0.");
        }
        if (mouvement.getTypeMouvement() == null || mouvement.getTypeMouvement().isBlank()) {
            throw new IllegalArgumentException("نوع الحركة (ENTREE أو SORTIE) ضروري.");
        }

        Produit produit = produitDAO.findById(mouvement.getProduitId());
        if (produit == null) {
            throw new IllegalArgumentException("المنتج غير موجود.");
        }

        String type = mouvement.getTypeMouvement().trim().toUpperCase();
        int nouvelleQuantite;

        if ("ENTREE".equals(type)) {
            nouvelleQuantite = produit.getQuantiteStock() + mouvement.getQuantite();
        } else if ("SORTIE".equals(type)) {
            if (produit.getQuantiteStock() < mouvement.getQuantite()) {
                throw new IllegalArgumentException("الكمية المتوفرة في المخزون غير كافية.");
            }
            nouvelleQuantite = produit.getQuantiteStock() - mouvement.getQuantite();
        } else {
            throw new IllegalArgumentException("نوع الحركة خاصو يكون ENTREE أو SORTIE.");
        }

        mouvement.setTypeMouvement(type);
        if (mouvement.getDateMouvement() == null) {
            mouvement.setDateMouvement(LocalDateTime.now());
        }

        boolean mouvementAjoute = mouvementDAO.insert(mouvement);
        if (!mouvementAjoute) {
            return false;
        }

        return produitDAO.updateQuantite(produit.getId(), nouvelleQuantite);
    }

    public List<Produit> getProduitsEnAlerte() throws SQLException {
        return produitDAO.findAll().stream()
                .filter(p -> p.getQuantiteStock() <= p.getSeuilAlerte())
                .toList();
    }
}
