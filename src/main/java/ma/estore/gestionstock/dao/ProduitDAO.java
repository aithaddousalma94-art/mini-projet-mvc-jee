package ma.estore.gestionstock.dao;

import java.sql.Connection;
import java.util.List;
import ma.estore.gestionstock.model.Produit;

public interface ProduitDAO {
    Produit findById(Connection conn, int id) throws Exception;
    List<Produit> findAll() throws Exception;
    void updateStock(Connection conn, int id, int nouveauStock) throws Exception;
    int countByCategorie(int categorieId) throws Exception;
}
