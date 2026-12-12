package ma.estore.gestionstock.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.util.List;
import ma.estore.gestionstock.dao.ProduitDAO;
import ma.estore.gestionstock.model.Produit;

public class ListerProduitsCommande implements Commande {

    private final ProduitDAO produitDAO;

    public ListerProduitsCommande(ProduitDAO produitDAO) {
        this.produitDAO = produitDAO;
    }

    @Override
    public void executer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            HttpSession session = request.getSession(false);
            if (session != null) {
                Object flashSuccess = session.getAttribute("flashSuccess");
                if (flashSuccess != null) {
                    request.setAttribute("flashSuccess", flashSuccess);
                    session.removeAttribute("flashSuccess");
                }

                Object flashError = session.getAttribute("flashError");
                if (flashError != null) {
                    request.setAttribute("flashError", flashError);
                    session.removeAttribute("flashError");
                }
            }

            List<Produit> produits = produitDAO.findAll();
            request.setAttribute("produits", produits);

            request.getRequestDispatcher("/WEB-INF/vues/produits.jsp").forward(request, response);
        } catch (Exception e) {
            throw new ServletException("Erreur lors du chargement de la liste des produits.", e);
        }
    }
}
