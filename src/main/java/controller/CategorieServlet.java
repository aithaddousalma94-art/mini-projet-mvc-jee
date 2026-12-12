
package controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;

import dao.CategorieDAO;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import modele.Categorie;

@WebServlet("/categories")
public class CategorieServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private CategorieDAO categorieDAO;

    @Override
    public void init() throws ServletException {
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
                    request.getRequestDispatcher("/WEB-INF/vues/categories/formulaire.jsp")
                           .forward(request, response);
                    break;

                case "modifier": {
                    String idParam = request.getParameter("id");
                    if (idParam != null && !idParam.isBlank()) {
                        int id = Integer.parseInt(idParam);
                        Categorie categorie = categorieDAO.findById(id);
                        request.setAttribute("categorie", categorie);
                    }
                    request.getRequestDispatcher("/WEB-INF/vues/categories/formulaire.jsp")
                           .forward(request, response);
                    break;
                }

                case "supprimer": {
                    String idParam = request.getParameter("id");
                    if (idParam != null && !idParam.isBlank()) {
                        int id = Integer.parseInt(idParam);
                        categorieDAO.delete(id);
                    }
                    response.sendRedirect(request.getContextPath() + "/categories");
                    break;
                }

                case "liste":
                default: {
                    List<Categorie> categories = categorieDAO.findAll();
                    request.setAttribute("categories", categories);
                    request.getRequestDispatcher("/WEB-INF/vues/categories/liste.jsp")
                           .forward(request, response);
                    break;
                }
            }
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'accès aux catégories", e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        String action = request.getParameter("action");
        String idParam = request.getParameter("id");
        String nom = request.getParameter("nom");
        String description = request.getParameter("description");

        Categorie categorie = new Categorie();
        categorie.setNom(nom != null ? nom.trim() : "");
        categorie.setDescription(description != null ? description.trim() : "");

        try {
            if ("modifier".equals(action) && idParam != null && !idParam.isBlank()) {
                categorie.setId(Integer.parseInt(idParam));
                categorieDAO.update(categorie);
            } else {
                categorieDAO.insert(categorie);
            }
            response.sendRedirect(request.getContextPath() + "/categories");
        } catch (SQLException e) {
            throw new ServletException("Erreur lors de l'enregistrement de la catégorie", e);
        }
    }
}

