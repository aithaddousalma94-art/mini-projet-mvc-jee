package ma.estore.gestionstock.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import ma.estore.gestionstock.model.Mouvement;
import ma.estore.gestionstock.service.StockService;

public class EnregistrerMouvementCommande implements Commande {

    private final StockService stockService;

    public EnregistrerMouvementCommande(StockService stockService) {
        this.stockService = stockService;
    }

    @Override
    public void executer(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();

        // Ila dkhlo b GET 3la /app?action=mouvement, n-rj3ohom l /app?action=produits
        if (!"POST".equalsIgnoreCase(request.getMethod())) {
            response.sendRedirect(request.getContextPath() + "/app?action=produits");
            return;
        }

        String produitIdParam = request.getParameter("produitId");
        String typeMouvement = request.getParameter("typeMouvement");
        String quantiteParam = request.getParameter("quantite");

        try {
            if (produitIdParam == null || produitIdParam.isBlank()
                    || typeMouvement == null || typeMouvement.isBlank()
                    || quantiteParam == null || quantiteParam.isBlank()) {
                throw new IllegalArgumentException("Veuillez remplir tous les champs du mouvement.");
            }

            int produitId = Integer.parseInt(produitIdParam.trim());
            int quantite = Integer.parseInt(quantiteParam.trim());
            String typeNormalise = typeMouvement.trim().toUpperCase();

            Mouvement mouvement = new Mouvement();
            mouvement.setProduitId(produitId);
            mouvement.setQuantite(quantite);
            // Adapte cette ligne si le setter dans Mouvement s'appelle setType(...)
            mouvement.setTypeMouvement(typeNormalise);

            stockService.enregistrerMouvement(mouvement);

            session.setAttribute("flashSuccess",
                    "Mouvement (" + typeNormalise + ") enregistré avec succès.");

            // Pattern PRG (Post-Redirect-Get) : redirection après POST
            response.sendRedirect(request.getContextPath() + "/app?action=produits");

        } catch (NumberFormatException e) {
            session.setAttribute("flashError", "L'identifiant produit et la quantité doivent être des nombres valides.");
            redirectionErreur(request, response, produitIdParam);
        } catch (IllegalArgumentException | IllegalStateException e) {
            session.setAttribute("flashError", e.getMessage());
            redirectionErreur(request, response, produitIdParam);
        } catch (Exception e) {
            throw new ServletException("Erreur technique lors de l'enregistrement du mouvement.", e);
        }
    }

    private void redirectionErreur(HttpServletRequest request, HttpServletResponse response, String produitIdParam)
            throws IOException {
        String redirectUrl = request.getContextPath() + "/app?action=produits";
        if (produitIdParam != null && !produitIdParam.isBlank()) {
            redirectUrl += "&produitId=" + URLEncoder.encode(produitIdParam.trim(), StandardCharsets.UTF_8);
        }
        response.sendRedirect(redirectUrl);
    }
}
