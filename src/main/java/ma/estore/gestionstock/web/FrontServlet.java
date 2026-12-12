package ma.estore.gestionstock.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import ma.estore.gestionstock.dao.ProduitDAO;
import ma.estore.gestionstock.dao.ProduitDAOImpl;
import ma.estore.gestionstock.service.StockService;

@WebServlet("/app")
public class FrontServlet extends HttpServlet {

    private final Map<String, Commande> commandes = new HashMap<>();

    @Override
    public void init() throws ServletException {
        ProduitDAO produitDAO = new ProduitDAOImpl();
        StockService stockService = new StockService();

        commandes.put("produits", new ListerProduitsCommande(produitDAO));
        commandes.put("mouvement", new EnregistrerMouvementCommande(stockService));
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        traiterRequete(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        traiterRequete(request, response);
    }

    private void traiterRequete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "produits";
        }

        Commande commande = commandes.get(action);
        if (commande == null) {
            response.sendError(HttpServletResponse.SC_NOT_FOUND, "Action introuvable : " + action);
            return;
        }

        commande.executer(request, response);
    }
}