<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="isEdit" value="${not empty produit && not empty produit.id}" />
<c:set var="pageTitle" value="${isEdit ? 'Modifier un produit' : 'Ajouter un produit'}" />
<%@ include file="../fragments/entete.jspf" %>

<div class="card" style="max-width: 650px; margin: 0 auto;">
    <h1 style="margin-bottom: 16px;">${isEdit ? 'Modifier le produit' : 'Ajouter un produit'}</h1>

    <form action="${pageContext.request.contextPath}/produits" method="post">
        <input type="hidden" name="action" value="${isEdit ? 'modifier' : 'ajouter'}">
        <c:if test="${isEdit}">
            <input type="hidden" name="id" value="${produit.id}">
        </c:if>

        <div class="form-group">
            <label for="code">Code produit</label>
            <input type="text"
                   id="code"
                   name="code"
                   value="${not empty code ? code : produit.code}"
                   required>
        </div>

        <div class="form-group">
            <label for="nom">Nom du produit</label>
            <input type="text"
                   id="nom"
                   name="nom"
                   value="${not empty nom ? nom : produit.nom}"
                   required>
        </div>

        <c:set var="currentCatId" value="${not empty categorieId ? categorieId : produit.categorieId}" />
        <div class="form-group">
            <label for="categorieId">Catégorie</label>
            <select id="categorieId" name="categorieId" required>
                <option value="">-- Choisir une catégorie --</option>
                <c:forEach var="cat" items="${categories}">
                    <option value="${cat.id}" ${currentCatId == cat.id ? 'selected' : ''}>${cat.nom}</option>
                </c:forEach>
            </select>
        </div>

        <div class="form-group">
            <label for="prix">Prix unitaire</label>
            <input type="number"
                   step="0.01"
                   min="0"
                   id="prix"
                   name="prix"
                   value="${not empty prix ? prix : produit.prix}"
                   required>
        </div>

        <div class="form-group">
            <label for="quantiteStock">Quantité en stock</label>
            <input type="number"
                   min="0"
                   id="quantiteStock"
                   name="quantiteStock"
                   value="${not empty quantiteStock ? quantiteStock : produit.quantiteStock}"
                   required>
        </div>

        <div class="form-group">
            <label for="seuilAlerte">Seuil d'alerte</label>
            <input type="number"
                   min="0"
                   id="seuilAlerte"
                   name="seuilAlerte"
                   value="${not empty seuilAlerte ? seuilAlerte : produit.seuilAlerte}"
                   required>
        </div>

        <div style="display: flex; gap: 10px;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/produits" class="btn btn-secondary">Annuler</a>
        </div>
    </form>
</div>

<%@ include file="../fragments/pied.jspf" %>
