package ma.estore.gestionstock.dao;

import java.sql.Connection;
import ma.estore.gestionstock.model.Mouvement;

public interface MouvementDAO {
    void insert(Connection conn, Mouvement mouvement) throws Exception;
}