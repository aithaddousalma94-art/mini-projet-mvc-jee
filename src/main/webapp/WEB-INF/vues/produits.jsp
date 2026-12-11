<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="ma.estore.gestionstock.model.Produit" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des Produits - Gestion de Stock</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 24px;
            background-color: #f9fafb;
            color: #111827;
        }
        h2, h3 {
            margin-bottom: 12px;
        }
        .alert-success {
            padding: 10px 14px;
            margin-bottom: 12px;
            border-radius: 6px;
            background-color: #dcfce7;
            color: #166534;
            border: 1px solid #86efac;
        }
        .alert-error {
            padding: 10px 14px;
            margin-bottom: 12px;
            border-radius: 6px;
            background-color: #fee2e2;
            color: #991b1b;
            border: 1px solid #fca5a5;
        }
        .card {
            background: #ffffff;
            padding: 16px;
            border-radius: 8px;
            border: 1px solid #e5e7eb;
            margin-bottom: 20px;
        }
        .form-row {
            display: flex;
            flex-wrap: wrap;
            gap: 12px;
            align-items: end;
        }
        .form-group {
            display: flex;
            flex-direction: column;
            gap: 4px;
        }
        input, select, button {
            padding: 8px 10px;
            border-radius: 5px;
            border: 1px solid #cbd5e1;
            font-size: 14px;
        }
        button {
            background-color: #2563eb;
            color: #ffffff;
            border: none;
            cursor: pointer;
            font-weight: bold;
        }
        button:hover {
            background-color: #1d4ed8;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            background: #ffffff;
        }
        th, td {
            border: 1px solid #e5e7eb;
            padding: 8px 10px;
            text-align: left;
        }
        th {
            background-color: #f1f5f9;
        }
        .stock-faible {
            background-color: #fef2f2;
            color: #b91c1c;
            font-weight: bold;
        }
    </style>
</head>
<body>
    <h2>Liste des Produits</h2>

    <%
        String flashSuccess = (String) session.getAttribute("flashSuccess");
        if (flashSuccess != null) {
            session.removeAttribute("flashSuccess");
        }
        String flashError = (String) session.getAttribute("flashError");
        if (flashError != null) {
            session.removeAttribute("flashError");
        }

        String messageSucces = (String) session.getAttribute("messageSucces");
        if (messageSucces != null) {
            session.removeAttribute("messageSucces");
        }
        String messageErreur = (String) session.getAttribute("messageErreur");
        if (messageErreur != null) {
            session.removeAttribute("messageErreur");
        }
    %>

    <% if (flashSuccess != null) { %>
        <div class="alert-success">${flashSuccess}</div>
    <% } %>
    <% if (messageSucces != null) { %>
        <div class="alert-success"><%= messageSucces %></div>
    <% } %>

    <% if (flashError != null) { %>
        <div class="alert-error">${flashError}</div>
    <% } %>
    <% if (messageErreur != null) { %>
        <div class="alert-error"><%= messageErreur %></div>
    <% } %>

    <div class="card">
        <h3>Enregistrer un mouvement de stock</h3>
        <form action="<%= request.getContextPath() %>/app?action=mouvement" method="post">
            <div class="form-row">
                <div class="form-group">
                    <label for="produitId">Produit</label>
                    <select id="produitId" name="produitId" required>
                        <option value="">-- Choisir un produit --</option>
                        <%
                            List<Produit> produitsForm = (List<Produit>) request.getAttribute("produits");
                            if (produitsForm != null) {
                                for (Produit pf : produitsForm) {
                        %>
                            <option value="<%= pf.getId() %>">
                                #<%= pf.getId() %> - <%= pf.getReference() %> (<%= pf.getDesignation() %> | Stock: <%= pf.getQuantiteStock() %>)
                            </option>
                        <%
                                }
                            }
                        %>
                    </select>
                </div>

                <div class="form-group">
                    <label for="typeMouvement">Type</label>
                    <select id="typeMouvement" name="typeMouvement" required>
                        <option value="ENTREE">ENTREE</option>
                        <option value="SORTIE">SORTIE</option>
                    </select>
                </div>

                <div class="form-group">
                    <label for="quantite">Quantité</label>
                    <input type="number" id="quantite" name="quantite" min="1" required>
                </div>

                <div class="form-group">
                    <button type="submit">Valider le mouvement</button>
                </div>
            </div>
        </form>
    </div>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Référence</th>
                <th>Désignation</th>
                <th>Prix unitaire</th>
                <th>Quantité en stock</th>
                <th>Seuil d'alerte</th>
            </tr>
        </thead>
        <tbody>
        <%
            List<Produit> produits = (List<Produit>) request.getAttribute("produits");
            if (produits != null && !produits.isEmpty()) {
                for (Produit p : produits) {
                    boolean stockBas = p.getQuantiteStock() <= p.getSeuilAlerte();
        %>
            <tr class="<%= stockBas ? "stock-faible" : "" %>">
                <td><%= p.getId() %></td>
                <td><%= p.getReference() %></td>
                <td><%= p.getDesignation() %></td>
                <td><%= p.getPrixUnitaire() %></td>
                <td><%= p.getQuantiteStock() %></td>
                <td><%= p.getSeuilAlerte() %></td>
            </tr>
        <%
                }
            } else {
        %>
            <tr>
                <td colspan="6">Aucun produit enregistré pour le moment.</td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</body>
</html>