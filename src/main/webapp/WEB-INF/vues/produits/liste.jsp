<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Produits - Gestion de Stock" />
<%@ include file="../fragments/entete.jspf" %>

<div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px;">
    <h1>Liste des produits</h1>
    <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/produits?action=ajouter" class="btn btn-primary">+ Nouveau produit</a>
    </c:if>
</div>

<c:if test="${not empty messageSucces or param.success == '1'}">
    <div class="alert alert-success">
        ${not empty messageSucces ? messageSucces : 'Opération effectuée avec succès.'}
    </div>
</c:if>

<c:if test="${not empty messageErreur or not empty erreur}">
    <div class="alert alert-error">
        ${not empty messageErreur ? messageErreur : erreur}
    </div>
</c:if>

<div class="card">
    <form action="${pageContext.request.contextPath}/produits" method="get" class="filter-bar">
        <input type="hidden" name="action" value="rechercher">

        <input type="text"
               name="motCle"
               placeholder="Rechercher par nom ou code..."
               value="${not empty motCle ? motCle : param.motCle}">

        <c:set var="selectedCat" value="${not empty categorieId ? categorieId : param.categorieId}" />
        <select name="categorieId">
            <option value="">Toutes les catégories</option>
            <c:forEach var="cat" items="${categories}">
                <option value="${cat.id}" ${selectedCat == cat.id ? 'selected' : ''}>${cat.nom}</option>
            </c:forEach>
        </select>

        <button type="submit" class="btn btn-primary">Filtrer</button>
        <a href="${pageContext.request.contextPath}/produits" class="btn btn-secondary">Réinitialiser</a>
    </form>

    <c:choose>
        <c:when test="${empty produits}">
            <p>Aucun produit trouvé.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>Code</th>
                        <th>Nom</th>
                        <th>Catégorie</th>
                        <th>Prix</th>
                        <th>Stock</th>
                        <th>Seuil</th>
                        <th>État</th>
                        <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
                            <th>Actions</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${produits}">
                        <tr>
                            <td>${p.code}</td>
                            <td>${p.nom}</td>
                            <td>${p.categorieNom}</td>
                            <td>${p.prix}</td>
                            <td>${p.quantiteStock}</td>
                            <td>${p.seuilAlerte}</td>
                            <td>
                                <c:choose>
                                    <c:when test="${p.quantiteStock <= p.seuilAlerte}">
                                        <span class="badge-alerte">Stock faible</span>
                                    </c:when>
                                    <c:otherwise>
                                        <span class="badge-ok">Disponible</span>
                                    </c:otherwise>
                                </c:choose>
                            </td>
                            <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
                                <td>
                                    <a href="${pageContext.request.contextPath}/produits?action=modifier&id=${p.id}"
                                       class="btn btn-warning">Modifier</a>
                                    <a href="${pageContext.request.contextPath}/produits?action=supprimer&id=${p.id}"
                                       class="btn btn-delete"
                                       data-confirm="Êtes-vous sûr de vouloir supprimer le produit ${p.nom} ?">Supprimer</a>
                                </td>
                            </c:if>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
</div>

<%@ include file="../fragments/pied.jspf" %>
