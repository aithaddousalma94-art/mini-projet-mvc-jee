<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Mouvements de Stock - Gestion de Stock" />
<%@ include file="../fragments/entete.jspf" %>

<h1>Mouvements de Stock</h1>

<c:if test="${param.success == '1'}">
    <div class="alert alert-success">
        تم تسجيل الحركة وتحديث المخزون بنجاح.
    </div>
</c:if>

<c:if test="${not empty erreur}">
    <div class="alert alert-error">
        ${erreur}
    </div>
</c:if>

<div class="card" style="margin-bottom: 20px;">
    <h2>Ajouter un mouvement</h2>
    <form action="${pageContext.request.contextPath}/mouvements"
          method="post"
          data-validate="positive-int">
        <div class="field">
            <label for="produitId">Produit :</label>
            <select id="produitId" name="produitId" required>
                <c:forEach var="p" items="${produits}">
                    <option value="${p.id}">
                        ${p.code} - ${p.nom} (Stock: ${p.quantiteStock})
                    </option>
                </c:forEach>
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
            <input type="number"
                   id="quantite"
                   name="quantite"
                   min="1"
                   data-positive
                   required>
        </div>

        <div class="field">
            <label for="motif">Motif :</label>
            <input type="text"
                   id="motif"
                   name="motif"
                   placeholder="Ex: Réapprovisionnement, Vente...">
        </div>

        <button type="submit" class="btn btn-primary">Enregistrer</button>
    </form>
</div>

<div class="card" style="margin-bottom: 20px;">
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
            <c:choose>
                <c:when test="${not empty alertes}">
                    <c:forEach var="a" items="${alertes}">
                        <tr>
                            <td>${a.code}</td>
                            <td>${a.nom}</td>
                            <td class="badge-alerte">${a.quantiteStock}</td>
                            <td>${a.seuilAlerte}</td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="4">Aucun produit en alerte pour le moment.</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<div class="card">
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
            <c:choose>
                <c:when test="${not empty mouvements}">
                    <c:forEach var="m" items="${mouvements}">
                        <tr>
                            <td>${m.id}</td>
                            <td>${m.typeMouvement}</td>
                            <td>${m.quantite}</td>
                            <td>${m.dateMouvement}</td>
                            <td>${m.motif}</td>
                            <td>${m.produitId}</td>
                        </tr>
                    </c:forEach>
                </c:when>
                <c:otherwise>
                    <tr>
                        <td colspan="6">Aucun mouvement enregistré.</td>
                    </tr>
                </c:otherwise>
            </c:choose>
        </tbody>
    </table>
</div>

<%@ include file="../fragments/pied.jspf" %>

