# SAE 4.02
##### Groupe : Yanis El Khabbouzi & Vincent Adriaenssens

## La description générale de l’application

LinkChat est une application web de type réseau social, conçu pour permettre aux utilisateurs de créer et de participer à des fils de discussion.
Inspirée d'applications modernes comme Discord, ou WhatsApp, LinkChat vise à favoriser les échanges entre les membres d'une communauté.

## Le MCD et le MLD réalisés
### MCD

![MCD](doc/Readme/img/mcdSAE.png)

### MLD

![MLD](doc/Readme/img/mldSAE.png)

## Les requêtes pertinentes de la partie 1 avec leurs significations
- Issu de notre DAO, voici les requêtes les plus pertinentes :
    - Messages
      - findById : Pour retrouver le message par son id ```select * from messages where mno =?```
      - likeMessage : Pour liker le message ```insert into reaction (uno, mno) values (?, ?)```
      - userLikeMessage : Pour savoir si l'utilisateur à like le message ```insert into reaction (uno,mno) values (?, ?)```
    - Thread
      - addUserInThread : Ajouter un utilisateur dans le thread ```insert into suivre(uno, tno) values(?, ?);```
      - listThreadByUserId : Liste les threads ou l'utilisateur est dedans ```select tno, nomthread, description, datecreation, t.uno, priver, keyThread from thread AS t JOIN suivre AS s USING (tno) WHERE s.uno = ?```
    - User
      - pseudoExist : Pour tester si son pseudo existe déjà ```select * from users where pseudo=?```
      - findByMail : Touver l'utilisateur grâce au mail ```select * from users where mail =?```



## La liste des entrées du/des contrôleurs avec leur fonctionnalité

#### 1. **AddUserThreadServlet**
- **Entrées :**
    - `threadId` (int) : Identifiant du thread auquel ajouter un utilisateur.
    - `mail` (String) : Adresse e-mail de l'utilisateur à ajouter.
- **Fonctionnalité :**
    - Vérifie si l'utilisateur avec l'e-mail donné existe.
    - Si l'utilisateur n'est pas déjà dans le thread, l'ajoute à ce thread.
    - Redirige vers la page du thread (`viewThread`) quel que soit le résultat.



#### 2. **Authentification**
- **Entrées :**
    - `pseudo` (String) : Pseudo de l'utilisateur.
    - `mdp` (String) : Mot de passe de l'utilisateur.
- **Fonctionnalité :**
    - Vérifie si le pseudo existe.
    - Si valide, récupère l'utilisateur, crée une session, et charge les threads accessibles.
    - Redirige vers la page des threads publics (`thread_public.jsp`) ou retourne à la page de connexion avec une erreur.


#### 3. **Register**
- **Entrées :**
    - `nom` (String), 
    - `prenom` (String), 
    - `mail` (String), 
    - `datenaiss` (String), 
    - `pseudo` (String), 
    - `mdp` (String) : Détails de l'utilisateur pour l'inscription.
- **Fonctionnalité :**
    - Vérifie si l'e-mail ou le pseudo est déjà utilisé.
    - Si non, enregistre le nouvel utilisateur et redirige vers la page de connexion.


#### 4. **CreateThreadServlet**
- **Entrées :**
    - `nom` (String) : Nom du thread.
    - `description` (String) : Description du thread.
    - `priver` (boolean) : Indique si le thread est privé.
- **Fonctionnalité :**
    - Crée un thread avec un identifiant unique.
    - Génère une clé aléatoire si le thread est privé.
    - Sauvegarde le thread et ajoute l'utilisateur créateur au thread.
    - Redirige vers la page des threads privés (`afficherThreadPrive`).


#### 5. **LikeServlet**
- **Entrées :**
    - `tno` (int) : Identifiant du thread.
    - `mno` (int) : Identifiant du message.
- **Fonctionnalité :**
    - Vérifie si l'utilisateur a déjà liké le message.
    - Si liké, retire le like ; sinon, ajoute un like.
    - Redirige vers la vue du thread.


#### 6. **MessageServlet**
- **Entrées :**
    - `threadId` (int), 
    - `message` (String), 
    - `datefin` (String, optionnelle), 
    - `image` (Part, optionnelle).
- **Fonctionnalité :**
    - Valide et sauvegarde un message avec contenu texte, image, et date d'expiration si fournie.
    - Redirige vers la vue du thread.


#### 7. **ProfilServlet**
- **Entrées :**
    - Aucun paramètre direct (utilise la session utilisateur).
- **Fonctionnalité :**
    - Récupère les threads associés à l'utilisateur et tous les threads existants.
    - Transmet ces informations à la JSP `profil.jsp`.


#### 8. **ThreadPriveServlet**
- **Entrées :**
    - Aucun paramètre direct (utilise la session utilisateur).
- **Fonctionnalité :**
    - Récupère et affiche les threads privés de l'utilisateur.
    - Transmet les données à `thread_prive.jsp`.

#### 9. **ThreadPublicServlet**
- **Entrées :**
    - Aucun paramètre direct (utilise la session utilisateur).
- **Fonctionnalité :**
    - Récupère et affiche les threads publics.
    - Transmet les données à `thread_public.jsp`.

#### 10. **ViewThreadServlet**
- **Entrées :**
    - `tno` (int) : Identifiant du thread à afficher.
- **Fonctionnalité :**
    - Récupère les détails du thread, les messages associés, et les utilisateurs du thread.
    - Identifie les messages likés par l'utilisateur.
    - Transmet toutes les données à `viewThread.jsp`.


#### 11. **ControleurRestUserThreads**
- **Entrées :**
    - Requête GET à `/userthreads/{uno}` où `{uno}` est l'ID utilisateur.
- **Fonctionnalité :**
    - Vérifie la validité de l'ID utilisateur.
    - Récupère l'utilisateur, ses threads, et les messages pour chaque thread.
    - Retourne un JSON contenant :
        - Détails utilisateur.
        - Liste des threads.
        - Messages par thread.

- **Exemple Réponse JSON :**
  ```json
  {
    "user": { ... },
    "threads": [ ... ],
    "messagesByThread": { "101": [ ... ] }
  }
  ```

## Les points techniques difficiles et comment ils ont été réglés.
- ```L'ajout de réaction``` : Lors de l'ajout d'une réaction, nous avons aperçu qu'elle était ajoutée au premier message du thread. Donc si on ajouté un like au deuxième message, c'était le premier message du thread qui prenait la réaction.

- ```Difficulté a installer un Framework pour le front``` : Lors du projet, nous avons voulu ajouter un Framework afin de pouvoir avancer plus efficacement, mais nous avons rencontré des difficultés lors de l'installation et de son utilisation. De ce fait, nous avons préféré réaliser tout le front à la main.

## Connexion au site
Vous devez modifier dans la class **DS** afin de pouvoir mettre vos logins de la base donnée dans les champs nécessaires.

Lancer les scripts SQL suivant : **sql/Base.sql** puis **sql/Import.sql**

Ensuite de compiler les classes 

Et lancer le serveur :)

## L’arborescence globale de l’application

```
├── compte.html
├── doc
│   ├── css
│   │   ├── compte.css
│   │   ├── login.css
│   │   ├── threadaccueil.css
│   │   └── thread.css
│   ├── images
│   │   ├── fleche.png
│   │   ├── fond_ecran_connexion.jpg
│   │   ├── like.png
│   │   ├── like_vide.png
│   │   ├── LinkChat.png
│   │   ├── send.png
│   │   └── upload.png
│   └── Readme
│       └── img
│           ├── mcdSAE.png
│           └── mldSAE.png
├── index.html
├── login.html
├── README.md
├── sql
│   ├── afficher_derniers_messages_par_thread.sql
│   ├── afficher_messages_par_utilisateur.sql
│   ├── afficher_reactions_utilisateur.sql
│   ├── afficher_threads_avec_plus_de_messages_que_seuil.sql
│   ├── afficher_threads_avec_plus_de_messages.sql
│   ├── afficher_threads_suivis.sql
│   ├── afficher_top_10_utilisateurs_avec_plus_de_messages.sql
│   ├── afficher_tous_les_threads.sql
│   ├── afficher_utilisateurs.sql
│   ├── afficher_utilisateurs_suivant_thread.sql
│   ├── Base.sql
│   ├── compter_messages_par_thread.sql
│   └── Import.sql
└── WEB-INF
    ├── src
    │   └── fr
    │       └── iutinfo
    │           └── linkchat
    │               ├── controler
    │               │   ├── AddUserThreadServlet.java
    │               │   ├── Authentification.java
    │               │   ├── ControleurRestUserThreads.java
    │               │   ├── CreateThreadServlet.java
    │               │   ├── LikeServlet.java
    │               │   ├── MessageServlet.java
    │               │   ├── ProfilServlet.java
    │               │   ├── Register.java
    │               │   ├── ThreadPriveServlet.java
    │               │   ├── ThreadPublicServlet.java
    │               │   └── ViewThreadServlet.java
    │               ├── dao
    │               │   ├── DS.java
    │               │   ├── MessageDAO.java
    │               │   ├── ThreadDAO.java
    │               │   └── UserDAO.java
    │               └── dto
    │                   ├── Message.java
    │                   ├── MyThread.java
    │                   ├── Reaction.java
    │                   └── User.java
    └── vue
        ├── profil.jsp
        ├── thread_prive.jsp
        ├── thread_public.jsp
        └── viewThread.jsp

```