<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="modele.Produit" %>
<%@ page import="modele.Mouvement" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Gestion des Mouvements de Stock</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 24px; background-color: #f7f8fa; color: #222; }
        h1, h2 { margin-bottom: 12px; }
        .box { background: #fff; padding: 16px; border-radius: 8px; margin-bottom: 20px; box-shadow: 0 1px 4px rgba(0,0,0,0.08); }
        .field { margin-bottom: 12px; }
        label { display: block; font-weight: bold; margin-bottom: 4px; }
        input, select { padding: 8px; width: 100%; max-width: 360px; box-sizing: border-box; }
        button { padding: 9px 16px; background: #1f6feb; color: #fff; border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background: #1558c0; }
        table { width: 100%; border-collapse: collapse; background: #fff; }
        th, td { border: 1px solid #ddd; padding: 9px; text-align: left; }
        th { background-color: #f0f2f5; }
        .alerte { color: #b42318; font-weight: bold; }
        .succes { color: #067647; font-weight: bold; margin-bottom: 12px; }
        .erreur { color: #b42318; font-weight: bold; margin-bottom: 12px; }
    </style>
</head>
<body>

<h1>Mouvements de Stock</h1>

<% if ("1".equals(request.getParameter("success"))) { %>
    <p class="succes">تم تسجيل الحركة وتحديث المخزون بنجاح.</p>
<% } %>

<% String erreur = (String) request.getAttribute("erreur"); %>
<% if (erreur != null) { %>
    <p class="erreur"><%= erreur %></p>
<% } %>

<div class="box">
    <h2>Ajouter un mouvement</h2>
    <form action="<%= request.getContextPath() %>/mouvements" method="post">
        <div class="field">
            <label for="produitId">Produit :</label>
            <select id="produitId" name="produitId" required>
                <%
                    List<Produit> produits = (List<Produit>) request.getAttribute("produits");
                    if (produits != null) {
                        for (Produit p : produits) {
                %>
                    <option value="<%= p.getId() %>">
                        <%= p.getCode() %> - <%= p.getNom() %> (Stock: <%= p.getQuantiteStock() %>)
                    </option>
                <%
                        }
                    }
                %>
            </select>
        </div>

        <div class="field">
            <label for="typeMouvement">Type de mouvement :</label>
            <select id="typeMouvement" name="typeMouvement" required>
                <option value="ENTREE">ENTREE</option>
                <option value="SORTIE">SORTIE</option>
            </select>
        </div>

        <div class="field">
            <label for="quantite">Quantité :</label>
            <input type="number" id="quantite" name="quantite" min="1" required>
        </div>

        <div class="field">
            <label for="motif">Motif :</label>
            <input type="text" id="motif" name="motif" placeholder="Ex: Réapprovisionnement, Vente...">
        </div>

        <button type="submit">Enregistrer</button>
    </form>
</div>

<div class="box">
    <h2>Produits en alerte de stock</h2>
    <table>
        <thead>
            <tr>
                <th>Code</th>
                <th>Nom</th>
                <th>Quantité en stock</th>
                <th>Seuil d'alerte</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Produit> alertes = (List<Produit>) request.getAttribute("alertes");
                if (alertes != null && !alertes.isEmpty()) {
                    for (Produit a : alertes) {
            %>
                <tr>
                    <td><%= a.getCode() %></td>
                    <td><%= a.getNom() %></td>
                    <td class="alerte"><%= a.getQuantiteStock() %></td>
                    <td><%= a.getSeuilAlerte() %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="4">Aucun produit en alerte pour le moment.</td>
                </tr>
            <%
                }
            %>
        </tbody>
    </table>
</div>

<div class="box">
    <h2>Historique des mouvements</h2>
    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Type</th>
                <th>Quantité</th>
                <th>Date</th>
                <th>Motif</th>
                <th>ID Produit</th>
            </tr>
        </thead>
        <tbody>
            <%
                List<Mouvement> mouvements = (List<Mouvement>) request.getAttribute("mouvements");
                if (mouvements != null && !mouvements.isEmpty()) {
                    for (Mouvement m : mouvements) {
            %>
                <tr>
                    <td><%= m.getId() %></td>
                    <td><%= m.getTypeMouvement() %></td>
                    <td><%= m.getQuantite() %></td>
                    <td><%= m.getDateMouvement() %></td>
                    <td><%= m.getMotif() != null ? m.getMotif() : "" %></td>
                    <td><%= m.getProduitId() %></td>
                </tr>
            <%
                    }
                } else {
            %>
                <tr>
                    <td colspan="6">Aucun mouvement enregistré.</td>
                </tr>
            <%
                }
            %>
        </tbody>
    </table>
</div>

</body>
</html>
