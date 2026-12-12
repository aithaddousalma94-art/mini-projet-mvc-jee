<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="isEdit" value="${not empty categorie && not empty categorie.id}" />
<c:set var="pageTitle" value="${isEdit ? 'Modifier une catégorie' : 'Ajouter une catégorie'}" />
<%@ include file="../fragments/entete.jspf" %>

<div class="card" style="max-width: 600px; margin: 0 auto;">
    <h1 style="margin-bottom: 16px;">${isEdit ? 'Modifier la catégorie' : 'Ajouter une catégorie'}</h1>

    <form action="${pageContext.request.contextPath}/categories" method="post">
        <input type="hidden" name="action" value="${isEdit ? 'modifier' : 'ajouter'}">
        <c:if test="${isEdit}">
            <input type="hidden" name="id" value="${categorie.id}">
        </c:if>

        <div class="form-group">
            <label for="nom">Nom de la catégorie</label>
            <input type="text"
                   id="nom"
                   name="nom"
                   value="${not empty nom ? nom : categorie.nom}"
                   required>
        </div>

        <div class="form-group">
            <label for="description">Description</label>
            <textarea id="description" name="description" rows="4">${not empty description ? description : categorie.description}</textarea>
        </div>

        <div style="display: flex; gap: 10px;">
            <button type="submit" class="btn btn-primary">Enregistrer</button>
            <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary">Annuler</a>
        </div>
    </form>
</div>

<%@ include file="../fragments/pied.jspf" %>
