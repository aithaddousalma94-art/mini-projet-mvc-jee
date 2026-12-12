# Gestion de Stock — Mini-Projet Jakarta EE (MVC)

Application web de gestion de stock développée avec **Jakarta EE 10**, **JSP / JSTL / EL**, **Servlets**, et **Apache Tomcat 10** selon l'architecture **MVC**.

## Fonctionnalités principales
* **Gestion des produits :** consultation, recherche/filtrage par mot-clé et catégorie, ajout, modification et suppression, avec état (`Disponible` / `Stock faible`).
* **Gestion des catégories :** consultation, recherche, ajout, modification et suppression.
* **Mouvements de stock & alertes :** enregistrement des opérations `ENTREE` et `SORTIE`, mise à jour automatique des quantités, affichage de l'historique et liste des produits en alerte (`quantiteStock <= seuilAlerte`).
* **Interface homogène :** utilisation de fragments JSP (`entete.jspf`, `pied.jspf`), feuilles de style (`style.css`), validation côté client (`app.js`) et messages de retour clairs.

## Architecture (MVC)
* **Modèle (`modele/`) :** `Produit`, `Categorie`, `Mouvement`, `Utilisateur`.
* **Accès aux données (`dao/`) :** `ConnexionBD`, `ProduitDAO`, `CategorieDAO`, `MouvementDAO`, `UtilisateurDAO`.
* **Service métier (`service/`) :** `StockService` (gestion du stock, alertes et règles métier).
* **Contrôleurs (`controller/`) :** `ProduitServlet`, `CategorieServlet`, `MouvementServlet`.
* **Vues (`WEB-INF/vues/`) :** pages JSP organisées par module (`produits/`, `categories/`, `mouvements/`) et `fragments/`.

## Prérequis & Exécution
1. Installer **JDK**, **Apache Tomcat 10**, et un serveur de base de données relationnelle.
2. Configurer les paramètres de connexion dans `src/main/resources/db.properties` (non versionné via `.gitignore`).
3. Déployer le projet sur **Tomcat 10** et accéder à l'application via le navigateur (ex. `http://localhost:8080/mini-projet-mvc-jee/produits`).
