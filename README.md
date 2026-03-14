# PROJET L3S6

# Membres de l'équipe : 

- HUSSAIN Awshan   -- Chef
- SCRICK Thomas  
- BELAL Damya 
- MOTTE Victorien 


## Semaine 1

## Tâches a affectuer : 

- Hussain Awshan :  Premiers tests du reflecteur
- Scrick Thomas  Réflechis a la conception websocket client/server
- Belal Damya :  Assimile les règles du jeu de Carcassone et réflechis a comment représenter une ligne de flux 

### Test du reflecteur (terminal) 

![Test reflecteur](images/reflecteur.png)  

## Semaine 2

## Ce qui a été réalisé pendant la séance : 

- Réflexion sur la conception "outils niveau message"

- Réalisation des diagrammes UML pour les classes Reflecteur/Message/WebSocketClient (avec WebSocketAdmin, WebSocketPlayer, WebSocketViewer qui héritent de WebSocketClient car même structure, comportement différents) 

- Choix d'utilisation du langage Haskell pour représenter la ligne de flux (Message) car utilise un système de parsing, Message sera utile pour les outils a implémenter plus tard comme replayer une partie enregistrée ou un outil de sauvegarde de flux de messages

- Code des différentes méthodes de Message (dont parseMessage et toString qui permettent respectivement de parser une ligne de flux en Message/reformer le Message en texte)

- Code de WebSocketClient et ses sous classes (admin, player, viewer) en python

- Début de code de Reflector.py avec les méthodes qui permettent dans un premier temp d'enregsitrer et retirer un client dans sa liste de clients 

- reflexion sur les diferente application

### arbitre
- envoie des carte au client joueur connecté
- verifie le placement des carte des joueur 
- compte les point de la partie en cours

### joueur naive
- reçois carte 
- affiche le jeu en text
- place carte

### joueur avancé
- reçois carte
- afiche le jeux dans une gui
- place carte
- verifie en avance les placement posible 

### bot 
- reçois carte 
- joue automatiquement

### UML de Reflecteur/Message/WebSocketClient

![Diagramme UML](images/uml.png)  

## Difficultés rencontrées 

- Divisions des tâches entres membres de l'équipe 
- Choix des langages a utiliser pour le projet (certains sont plus a l'aise dans d'autres et vice versa)
- Conflits git/gitignore

## Semaine 3

### Ce qui a été réalisé pendant la séance : 

- Implementation de la classe Action : représente une action envoyée par un client. Composé d'un mot-clé et de paramètres, et peut être transformée en une ligne de texte du protocole à envoyer au réflecteur

- Implémentation d’un Recorder permettant de se connecter à un serveur WebSocket et d’enregistrer le flux de messages dans un fichier .log 

- Implémentation d’un Replayer permettant de relire hors ligne un fichier .log et d’afficher les messages dans l’ordre exact de réception

- Vérification du bon fonctionnement des outils à l’aide de fichiers de log générés lors de tests avec un serveur WebSocket

- Première réflexion autour de la conception d’un outil analyseur permettant d’exploiter les fichiers de log produits par le recorder pour obtenir des statistiques sur les parties

- UML et réflexion sur la manière de modéliser les règles du jeu et sur leur future implémentation dans le projet

- Test du reflecteur Python (Reflector.py) à l’aide de clients WebSocket, permettant de vérifier la connexion, la diffusion des messages et la gestion des connexions/déconnexions

### Test Reflecteur.py
![Reflecteur.py](images/reflecteurpython.png)  


## Difficultés rencontrées 

- Gestion des connexions et déconnexions des clients WebSocket lors des tests du reflecteur Python
- Conflits git/gitignore

