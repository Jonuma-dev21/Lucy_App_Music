# Cahier de Bord

### Mercredi 15 Octobre 2025 
J’ai initialisé le projet **Lucy**, dont le nom m’a été inspiré par ma mère, et commencé à travailler sur les différentes composantes.

### Lundi 20 Octobre 2025 
Aujourd’hui, j’ai travaillé sur le composant `TrackItem`, qui permet d’afficher une musique. Pour l’instant, il s’agit seulement d’un composant visuel et il n’est pas encore lié à un événement. 
Il manque encore un peu de refactoring dans cette partie pour améliorer la lisibilité et la réutilisabilité du code.

### Jeudi 30 octobre

Aujourd’hui, j’ai commencé à mieux structurer les fichiers du projet en séparant les éléments exécutables des documents de présentation et de documentation. J'ai mis les  éléments exécutables dans le fichier **bin**.
J’ai également ajouté un nouvel élément graphique : **la barre de recherche**.

### Mercredi 5 Novembre (03:50)

Ce matin, avant la séance, j’ai travaillé sur la **documentation du projet Lucy** afin de mieux visualiser le contexte et les limites du projet.  
J’ai commencé par identifier **quatre types d’acteurs principaux** dans l’application :

- **Internaute** : utilisateur non connecté, qui ne laisse aucune trace.  
- **Utilisateur** : membre standard, disposant d’un compte personnel.  
- **Créateur** : artiste ou musicien pouvant ajouter des contenus multimédias (musiques, albums, etc.).  
- **Administrateur** : gestionnaire de la plateforme, disposant de tous les droits sur les comptes et le contenu.

Pour le moment, seuls les deux premiers acteurs (**Internaute** et **Utilisateur**) seront pris en compte, compte tenu du temps disponible.

J’ai également commencé à rédiger et superviser plusieurs **scénarios de cas d’utilisation**, proposés en partie avec l’aide de *ChatGPT*, afin de mieux comprendre la structure générale et les interactions fréquentes de l’application.

### Mercreid 19 Novembre
Aujourd’hui, j’ai restructuré le projet en mettant en place une architecture basée sur la Clean Architecture ainsi que le modèle MVVM, qui s’intègre très bien avec Jetpack Compose pour les projets Kotlin.
 
### Mercredi 26 Novembre

Aujourd’hui, j’ai reussi à me connecter à l’API iTunes grâce à Retrofit afin de récupérer des données en fonction du nom d’un artiste.  
L’API renvoie un JSON et j’ai utilisé **Moshi** pour le parser et transformer la réponse en objets Kotlin.

J’ai du respecter  l'architecture **Clean Architecture + MVVM**, en mettant en place :
- un **Repository** pour gérer les appels réseau ,
- un **ViewModel** pour exécuter la requête et exposer les données à l’UI,
- une **MusicListScreen** qui observe les données via un `StateFlow`.

Pour tester, j’ai commencé par afficher uniquement les URLs des images dans le **Logcat**.  
Ensuite, j’ai affiché les donnees dans une **LazyColumn** en ajoutant mes *TrackItems*, puis j'ai utilisé **Coil** pour charger les images depuis leurs URLs.

On voir tout ça dans Ces étapes :

 Appel API → Parsing JSON → Mapping → ViewModel → UI


### Mercredi 03 Novembre

Aujourd’hui, mon objectif était de connecter mon repository à la base de données `LucyDatabase` ainsi qu’à l’API iTunes, afin que le repository récupère d’abord les données en local et, si elles ne sont pas trouvées, les cherche ensuite sur la base locale ou via l’API.

Pour gérer les musiques favorites, j’ai créé une table `Favorite`. Ce choix est motivé par le volume de données utilisé : il est plus judicieux d’avoir une base dédiée aux favoris.

Pour respecter la clean architecture, j’ai subdivisé le package `data` en deux sous-packages : `api` et `db`.  
Dans `db`, je gère pour le moment les accès aux deux tables : `TrackEntity` et `FavoriteTrackEntity`.

Mon objectif avant la prochaine séance est d’avoir l’ensemble correctement connecté, et d’ajouter la table `Artiste`, ainsi que potentiellement la table `Albums`.
