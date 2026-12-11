USE gestion_stock_db;

INSERT INTO utilisateur (nom, email, mot_de_passe, role) VALUES
('Admin Magasin', 'admin@magasin.ma', 'admin123', 'ADMIN'),
('Employe Stock', 'user@magasin.ma', 'user123', 'USER');

INSERT INTO categorie (nom, description) VALUES
('Informatique', 'Ordinateurs, claviers, souris et accessoires'),
('Bureautique', 'Papier, stylos, classeurs et fournitures'),
('Telephonie', 'Smartphones, chargeurs et coques'),
('Reseau', 'Cables, switchs et routeurs'),
('Audio', 'Casques, ecouteurs et enceintes'),
('Stockage', 'Cles USB, disques durs et cartes memoire'),
('Impression', 'Imprimantes, toners et cartouches'),
('Energie', 'Multiprises, batteries et adaptateurs'),
('Accessoires', 'Supports, sacs et protections'),
('Eclairage', 'Lampes de bureau et LED');

INSERT INTO produit (code, nom, prix_unitaire, quantite_stock, seuil_alerte, categorie_id) VALUES
('PRD-001', 'Clavier mecanique AZERTY', 240.00, 25, 5, 1),
('PRD-002', 'Souris optique sans fil', 110.00, 30, 6, 1),
('PRD-003', 'Ramette papier A4 80g', 55.00, 60, 10, 2),
('PRD-004', 'Lot 12 stylos bleus', 28.00, 40, 8, 2),
('PRD-005', 'Chargeur USB-C rapide', 95.00, 18, 5, 3),
('PRD-006', 'Cable RJ45 Cat6 5m', 35.00, 50, 10, 4),
('PRD-007', 'Casque audio filaire', 150.00, 12, 4, 5),
('PRD-008', 'Cle USB 64Go', 85.00, 22, 5, 6),
('PRD-009', 'Cartouche encre noire', 190.00, 9, 3, 7),
('PRD-010', 'Multiprise 6 prises', 120.00, 15, 4, 8);

INSERT INTO mouvement (type_mouvement, quantite, motif, produit_id, utilisateur_id) VALUES
('ENTREE', 25, 'Reception fournisseur initial', 1, 1),
('ENTREE', 30, 'Reception fournisseur initial', 2, 1),
('ENTREE', 60, 'Approvisionnement bureau', 3, 1),
('ENTREE', 40, 'Approvisionnement bureau', 4, 1),
('ENTREE', 18, 'Reception commande telephonie', 5, 1),
('ENTREE', 50, 'Reception cables reseau', 6, 1),
('ENTREE', 12, 'Reception accessoires audio', 7, 1),
('ENTREE', 22, 'Reception stockage', 8, 1),
('ENTREE', 9, 'Reception consommables impression', 9, 1),
('SORTIE', 5, 'Vente client magasin', 1, 2);
