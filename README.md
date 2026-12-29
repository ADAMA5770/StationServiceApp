# StationServiceApp

Application de bureau en Java Swing pour une station-service : ventes de carburant, ventes de la boutique et tableau de bord.

Projet d'apprentissage de 2025, fait pour pratiquer Java, JDBC et l'organisation en couches.

## Fonctions

- Connexion avec trois rôles : administrateur, caissier, technicien
- Menu différent selon le rôle
- Tableau de bord avec les totaux des ventes
- Graphiques des ventes de carburant et de produits (JFreeChart)

Certains modules du menu affichent encore « en développement ».

## Technique

- Java, Swing, JFreeChart
- MySQL avec JDBC, requêtes préparées
- Couches `model`, `dao`, `controller`, `view`
- Projet NetBeans (Ant)

## Lancer

Ajouter le pilote MySQL Connector/J au projet, puis définir :

| Variable | Valeur par défaut |
|---|---|
| `DB_URL` | `jdbc:mysql://localhost:3306/station_service` |
| `DB_USERNAME` | `root` |
| `DB_PASSWORD` | vide |

La classe de départ est `com.stationservice.main.Main`.

## Limite connue

Les mots de passe des utilisateurs sont enregistrés en clair dans la base, avec des comptes de démonstration. Je les ai hachés avec BCrypt dans mon projet suivant, [MessagerieApp](https://github.com/ADAMA5770/MessagerieApp). Cette version ne doit pas servir en production.
