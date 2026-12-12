package controller;

import dao.MouvementDAO;
import dao.ProduitDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.util.List;
import modele.Mouvement;
import modele.Produit;
import service.StockService;

@WebServlet("/mouvements")
public class MouvementServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final StockService stockService = new StockService();
    private final MouvementDAO mouvementDAO = new MouvementDAO();
    private final ProduitDAO produitDAO = new ProduitDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        try {
            List<Mouvement> mouvements = mouvementDAO.findAll();
            List<Produit> produits = produitDAO.findAll();
            List<Produit> alertes = stockService.getProduitsEnAlerte();

            request.setAttribute("mouvements", mouvements);
            request.setAttribute("produits", produits);
            request.setAttribute("alertes", alertes);

            request.getRequestDispatcher("/WEB-INF/vues/mouvements/mouvements.jsp")
                   .forward(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur lors du chargement des mouvements.", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        try {
            String produitIdParam = request.getParameter("produitId");
            String quantiteParam = request.getParameter("quantite");
            String typeMouvement = request.getParameter("typeMouvement");
            String motif = request.getParameter("motif");

            if (produitIdParam == null || produitIdParam.isBlank()
                    || quantiteParam == null || quantiteParam.isBlank()) {
                throw new IllegalArgumentException("المرجو اختيار المنتج وإدخال الكمية.");
            }

            int produitId = Integer.parseInt(produitIdParam.trim());
            int quantite = Integer.parseInt(quantiteParam.trim());

            Mouvement mouvement = new Mouvement();
            mouvement.setProduitId(produitId);
            mouvement.setTypeMouvement(typeMouvement);
            mouvement.setQuantite(quantite);
            mouvement.setMotif(motif != null ? motif.trim() : "");
            mouvement.setDateMouvement(LocalDateTime.now());

            stockService.enregistrerMouvement(mouvement);

            response.sendRedirect(request.getContextPath() + "/mouvements?success=1");
        } catch (NumberFormatException e) {
            request.setAttribute("erreur", "الكمية أو معرف المنتج غير صحيح.");
            doGet(request, response);
        } catch (IllegalArgumentException e) {
            request.setAttribute("erreur", e.getMessage());
            doGet(request, response);
        } catch (SQLException e) {
            throw new ServletException("Erreur base de données lors de l'enregistrement du mouvement.", e);
        }
    }
}
