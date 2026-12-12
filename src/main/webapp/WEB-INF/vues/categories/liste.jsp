<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:set var="pageTitle" value="Catégories - Gestion de Stock" />
<%@ include file="../fragments/entete.jspf" %>

<div style="display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px;">
    <h1>Liste des catégories</h1>
    <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
        <a href="${pageContext.request.contextPath}/categories?action=ajouter" class="btn btn-primary">+ Nouvelle catégorie</a>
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
    <form action="${pageContext.request.contextPath}/categories" method="get" class="filter-bar">
        <input type="hidden" name="action" value="rechercher">
        <input type="text"
               name="motCle"
               placeholder="Rechercher une catégorie..."
               value="${not empty motCle ? motCle : param.motCle}">
        <button type="submit" class="btn btn-primary">Rechercher</button>
        <a href="${pageContext.request.contextPath}/categories" class="btn btn-secondary">Réinitialiser</a>
    </form>

    <c:choose>
        <c:when test="${empty categories}">
            <p>Aucune catégorie trouvée.</p>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Nom</th>
                        <th>Description</th>
                        <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
                            <th>Actions</th>
                        </c:if>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="cat" items="${categories}">
                        <tr>
                            <td>${cat.id}</td>
                            <td>${cat.nom}</td>
                            <td>${cat.description}</td>
                            <c:if test="${sessionScope.utilisateur.role == 'ADMIN'}">
                                <td>
                                    <a href="${pageContext.request.contextPath}/categories?action=modifier&id=${cat.id}"
                                       class="btn btn-warning">Modifier</a>
                                    <a href="${pageContext.request.contextPath}/categories?action=supprimer&id=${cat.id}"
                                       class="btn btn-delete"
                                       data-confirm="Êtes-vous sûr de vouloir supprimer la catégorie ${cat.nom} ?">Supprimer</a>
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
