# P4P, Puissance 4 Plus

Projet Java du module Info2B (Interfaces visuelles), en cours de développement.

Un jeu de plateau à deux joueurs dérivé du Puissance 4. Sur un plateau de 4 × 4 cases, les galets **s'empilent** : 8 galets clairs, 8 foncés et 8 orangés neutres, placés au départ dans les coins.

![Fenêtre de jeu](captures/fenetre-jeu.jpg)

## Ce qui est réalisé
- Interface Swing : panneau des joueurs, plateau de 4 × 4 piles créé dynamiquement, galets à déposer, messages
- Classes `Case` et `Plateau` pour représenter les piles de galets
- Gestion des joueurs : ajout avec pseudo et photo, sélection, consultation
- Historique des parties (`Partie`, `LesParties`) pour le classement et les scores

## En cours
- Règles de placement des galets et fin de partie

## Lancer le projet
Ouvrir le dossier dans NetBeans, puis exécuter la classe `P4P`.

**Technologies :** Java, Swing, NetBeans

## Droits

© 2026 Sophia Mounoki. Tous droits réservés.
Ce code est publié pour présenter mon travail. Il ne peut pas être copié ni réutilisé sans mon accord.
