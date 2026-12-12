package controller;

import java.io.IOException;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import dao.CategorieDAO;
import dao.ProduitDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modele.Categorie;
import modele.Produit;

@WebServlet("/produits")
public class ProduitServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private ProduitDAO produitDAO;
    private CategorieDAO categorieDAO;

    @Override
    public void init() throws ServletException {
        produitDAO = new ProduitDAO();
        categorieDAO = new CategorieDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        if (action == null || action.isBlank()) {
            action = "liste";
        }

        try {
            switch (action) {
                case "ajouter":
                    request.getRequestDispatcher("/WEB-INF/vues/produits/formulaire.jsp")
                           .forward(request, response);
                    break;

                case "modifier": {
                    String idParam = request.getParameter("id");
                    if (idParam != null && !idParam.isBlank()) {
                        int id = Integer.parseInt(idParam);
                        Produit produit = produitDAO.findById(id);
                        request.setAttribute("produit", produit);
                    }
                    request.getRequestDispatcher("/WEB-INF/vues/produits/formulaire.jsp")
                           .forward(request, response);
                    break;
                }

                case "supprimer": {
                    String idParam = request.getParameter("id");
                    if (idParam != null && !idParam.isBlank()) {
                        int id = Integer.parseInt(idParam);
                        produitDAO.delete(id);
                    }
                    response.sendRedirect(request.getContextPath() + "/produits");
                    break;
                }

                case "rechercher": {
                    String motCle = request.getParameter("motCle");
                    List<Produit> all = produitDAO.findAll();
                    List<Produit> filtres = new ArrayList<>();

                    if (motCle != null && !motCle.isBlank()) {
                        String q = motCle.trim().toLowerCase();
                        for (Produit p : all) {
                            boolean matchNom = p.getNom() != null && p.getNom().toLowerCase().contains(q);
                            boolean matchCode = p.getCode() != null && p.getCode().toLowerCase().contains(q);
                            if (matchNom || matchCode) {
                                filtres.add(p);
                            }
                        }
                    } else {
                        filtres.addAll(all);
                    }

                    remplirCategories(filtres);
                    request.setAttribute("produits", filtres);
                    request.setAttribute("motCle", motCle);
                    request.getRequestDispatcher("/WEB-INF/vues/produits/liste.jsp")
                           .forward(request, response);
                    break;
                }

                case "liste":
                default: {
                    List<Produit> produits = produitDAO.findAll();
                    remplirCategories(produits);
                    request.setAttribute("produits", produits);
                    request.getRequestDispatcher("/WEB-INF/vues/produits/liste.jsp")
                           .forward(request, response);
                    break;
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'accès aux produits", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String idParam = request.getParameter("id");
        String code = request.getParameter("code");
        String nom = request.getParameter("nom");
        String prixParam = request.getParameter("prixUnitaire");
        String quantiteParam = request.getParameter("quantiteStock");
        String seuilParam = request.getParameter("seuilAlerte");
        String categorieIdParam = request.getParameter("categorieId");

        Produit produit = new Produit();
        produit.setCode(code != null ? code.trim() : "");
        produit.setNom(nom != null ? nom.trim() : "");

        if (prixParam != null && !prixParam.isBlank()) {
            produit.setPrixUnitaire(new BigDecimal(prixParam.trim()));
        } else {
            produit.setPrixUnitaire(BigDecimal.ZERO);
        }

        produit.setQuantiteStock(parseIntOrDefault(quantiteParam, 0));
        produit.setSeuilAlerte(parseIntOrDefault(seuilParam, 0));
        produit.setCategorieId(parseIntOrDefault(categorieIdParam, 0));

        try {
            if ("modifier".equals(action) && idParam != null && !idParam.isBlank()) {
                produit.setId(Integer.parseInt(idParam));
                produitDAO.update(produit);
            } else {
                produitDAO.insert(produit);
            }
            response.sendRedirect(request.getContextPath() + "/produits");
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'enregistrement du produit", e);
        }
    }

    private void remplirCategories(List<Produit> produits) throws SQLException {
        if (produits == null || produits.isEmpty()) {
            return;
        }
        Map<Integer, String> nomsCategories = new HashMap<>();
        for (Categorie c : categorieDAO.findAll()) {
            nomsCategories.put(c.getId(), c.getNom());
        }
        for (Produit p : produits) {
            String nomCat = nomsCategories.get(p.getCategorieId());
            p.setCategorieNom(nomCat != null ? nomCat : "—");
        }
    }

    private int parseIntOrDefault(String value, int defaultValue) {
        if (value == null || value.isBlank()) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(value.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }
}

