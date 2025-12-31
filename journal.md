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


### Mercredi 03 Décembre

Aujourd’hui, mon objectif était de connecter mon repository à la base de données `LucyDatabase` ainsi qu’à l’API iTunes, afin que le repository récupère d’abord les données en local et, si elles ne sont pas trouvées, les cherche ensuite sur la base locale ou via l’API.

Pour gérer les musiques favorites, j’ai créé une table `Favorite`. Ce choix est motivé par le volume de données utilisé : il est plus judicieux d’avoir une base dédiée aux favoris.

Pour respecter la clean architecture, j’ai subdivisé le package `data` en deux sous-packages : `api` et `db`.  
Dans `db`, je gère pour le moment les accès aux deux tables : `TrackEntity` et `FavoriteTrack`.

Mon objectif avant la prochaine séance est d’avoir l’ensemble correctement connecté, et d’ajouter la table `Artiste`, ainsi que potentiellement la table `Albums`.

### Mardi 9 Décembre 
J'avais des erreurs lié  à gradle et les dépendances a l'utlisation de room, le probleme venait de fait que j'utlise une version > 1.9.0, ce qui demandait une version de la bibliotheque ksp adapté .

### Mercredi 10 décembre

En utilisant le TD réalisé sur la navigation, j’ai mis en place la navigation de l’application **Lucy**.  
Pour l’instant, il n’y a pas encore de gestion des boutons, mais il est possible de naviguer et de scroller correctement entre les écrans.

Pour les écrans, j’en ai mis **quatre** pour l’instant :

- **HomeScreen** :  
  C’est l’écran d’accueil destiné à recevoir l’utilisateur, en lui proposant une liste de **100 musiques**.

- **SearchScreen** :  
  Pas encore implémenté, mais cet écran permettra de faire une recherche sur un `item` et d’afficher le résultat correspondant.

- **LibraryScreen** :  
  Pour l’instant vide également, mais il servira, si le temps le permet, à gérer les musiques sauvegardées et éventuellement des playlists.

- **FavoriteScreen** :  
  Pour l’instant vide aussi, il servira à gérer les musiques favorites.

Pour gérer ces écrans, j’ai créé la classe **NavGraph**, située dans le package `presentation.navigation`.  
Cette classe permet de gérer la navigation entre les quatre écrans.

Un autre défi a été de configurer la classe **data.repository.MusicRepository**, tout en respectant les principes de la **Clean Architecture**.

Pour passer de `MusicTrack` à `TrackEntity` et inversement, j’ai créé des **mappers** afin de séparer la logique métier entre les deux classes :  
- `MusicTrack` est utilisé au niveau du ViewModel  
- `TrackEntity` est utilisé au niveau de la base de données

---

#### Remplissage de la base de données et de l’écran d’accueil

J’ai configuré `MusicRepository` de sorte qu’au lancement de l’application, **si la base de données est vide, elle soit automatiquement remplie**.

Les données envoyées directement vers `presentation.viewmodel.MusicViewModel` proviennent **exclusivement de la base de données**.  
Ainsi, toute la configuration passe d’abord par la base de données avant de faire appel à l’API.

Par exemple, lors d’une recherche locale :
- si la musique existe dans la base, elle est retournée directement ;
- si elle n’existe pas, une requête est envoyée à l’API ;
- la musique récupérée depuis l’API est ensuite ajoutée à la base de données.


### Mercredi 17 Décembre 
Avant j'ai pu configurer L'entite `FavoriteTrack` de sorte qu'il gere les favori en stockant les id des musiques favories et l'entite `TrackEntity` n'avait pas de d'attributs pour stocker le `favori` . Mais avec  ces nouvelles configurations J'ai ajoute l'attribut `isFavorite` pour pouvoir mieux gerer les favori.

Pour mettre en place Les Favori j'ai du reecris les classes `trackdao` pour faire d'utiliser des `flows` au lieu de `List<TrackEntity>`.

Miantenant depuis le `MusicRepository` je combine ces trois 
- **favoriteTracks**: Qui stocke un flot de musiques avec `isFavorite=1`
- **networkFlow**: Qui Stocke un flow créé a partir des trcak envoyer par l'Api
- **allTracks**: Qui sctoque tous les tracks envoyer depuis la base de donnees.

J'ai changer de logique pour accerder aux donnnees avant les requtes etait envoyer en local par defaut et l'Api servait de relais, maintenant cest l'inverse.

#### **initialisation de la base de donnnees**.
Depuis le lencemant de la `Musicviewmodel` avec ca fonctionne init , la base de donnes est initialiser si elle est vide.


#### Gestion des flows
Pour gerer Ces differnetes flows, j'ai du utliser **combine**, qui est un operateur qui permet de fusionner plusieus flows en un seul flow.
J'ai combiner ces 3 flows, pour qua chaque modifications de lun des flows que les ecrans `FavoriteScreen` et `Homescreen` doivent etre notifier depuis un stateflow , ce staeflow est une conversion des flows envoyes depuis le repository pour que ces ecran associes a ce viewmodel soit mise a jour.

Mais pour linstant j'ai un petit soucis commme je viens de  le voir avec le prof de Td lors dune demonstration c'est que quand j'ajoute un `item` en favori le bouton favori sera mise que lorsque je change d'ecran. 

### Mercredi 17 décembre

Auparavant, j’avais configuré l’entité `FavoriteTrack` de sorte qu’elle gère les favoris en stockant uniquement les identifiants des musiques favorites.  
L’entité `TrackEntity` ne possédait donc pas d’attribut permettant de stocker l’état de favori.

Avec les nouvelles configurations, j’ai ajouté l’attribut `isFavorite` dans `TrackEntity` afin de mieux gérer les favoris directement au niveau des musiques, tout en simplifiant la structure de la base de données.

Pour mettre en place la gestion des favoris, j’ai dû réécrire les classes `TrackDao` afin d’utiliser des **Flow** au lieu de `List<TrackEntity>`.  
Cela permet d’observer les changements en temps réel et de rendre l’interface utilisateur réactive aux modifications des données.

---

### Combinaison des flux dans le repository

Depuis le `MusicRepository`, je combine désormais plusieurs flux afin de centraliser la gestion des données :

- **favoriteTracks** :  
  Stocke un flot de musiques dont `isFavorite = 1`, utilisé principalement pour l’écran des favoris.

- **networkFlow** :  
  Stocke un Flow créé à partir des musiques envoyées par l’API distante.

- **allTracks** :  
  Stocke l’ensemble des musiques provenant de la base de données locale.

Ces différents flux sont combinés afin d’obtenir une source de données unique et cohérente, utilisée par le `MusicViewModel`.  
Cette approche permet de maintenir la synchronisation entre la base de données locale, les données distantes et l’état des favoris.

J’ai également modifié la logique d’accès aux données.  
Auparavant, les requêtes étaient effectuées en local par défaut et l’API servait uniquement de relais.  
Désormais, l’API est interrogée en priorité, et les données récupérées sont persistées localement afin d’être réutilisées hors connexion.

---

### Initialisation de la base de données

Depuis le lancement du `MusicViewModel`, grâce au bloc `init`, la base de données est automatiquement initialisée si elle est vide.  
Cette initialisation permet de garantir que l’écran d’accueil affiche des données dès le premier lancement de l’application, sans nécessiter d’action de l’utilisateur.

---

### Gestion des Flow et mise à jour de l’interface

Pour gérer ces différents flux, j’ai utilisé l’opérateur **`combine`**, qui permet de fusionner plusieurs Flow en un seul flux observable.

Les Flow provenant du repository sont ensuite convertis en `StateFlow` dans le ViewModel.  
Ces `StateFlow` sont observés par les écrans **`HomeScreen`** et **`FavoriteScreen`**, ce qui permet une mise à jour automatique de l’interface lors de toute modification des données (ajout ou suppression d’un favori, mise à jour de la base, nouvelles données provenant de l’API).

L’architecture mise en place respecte le pattern **MVVM** :
- le repository gère la récupération et la combinaison des données ;
- le ViewModel expose uniquement l’état à l’interface via des `StateFlow` ;
- les écrans se contentent d’observer ces états et de déclencher des actions utilisateur.

Cependant, un problème subsiste :  
lorsqu’un élément est ajouté ou retiré des favoris, le bouton favori n’est mis à jour visuellement qu’après un changement d’écran.  
Ce comportement a été observé lors d’une démonstration avec le professeur de TD et sera corrigé afin d’assurer une mise à jour instantanée de l’interface.

### Samedi 20 décembre
Concernant le probleme etait lié à la mise à jour des favoris, j’ai identifié la cause du problème au niveau du composable `TrackItem`. 
Celui-ci utilisait une variable locale définie avec `remember`, destinée à stocker l’état du favori, ce qui entraînait une désynchronisation entre l’état réel des données et l’état affiché dans l’interface utilisateur.

Cette approche empêchait la recomposition correcte du composable lors des changements de l’état `isFavorite` émis par le `StateFlow` de `**Musicviewmodel**`.

La solution a consisté à supprimer toute gestion d’état locale dans le composable et à s’appuyer exclusivement sur le mécanisme de recomposition de Jetpack Compose, en utilisant directement la valeur `isFavorite` provenant du modèle `MusicTrack`.

Grâce à cette correction, l’interface utilisateur reflète immédiatement les modifications apportées aux favoris, sans nécessiter de changement d’écran.

Par ailleurs, j’ai commencé à completer l’écran **`SearchScreen`**, afin de gérer la recherche de musiques, aussi bien en local que via l’API distante.

### Lundi 22 décembre

Pour mettre en place la **recherche**, j’ai créé une nouvelle classe de ViewModel, `SearchViewModel`, ainsi qu’un repository `SearchRepository`, afin de mieux séparer la logique métier entre les deux sources de vérité :  
- les données utilisées directement dans l’application,  
- et celles récupérées via `SearchScreen`.

---

#### Fonctionnement côté utilisateur

J’ai mis en place deux types de recherches, modifiables à l’aide de boutons : **locale** et **distante**.

- **Recherche locale** :  
  L’utilisateur saisit une chaîne de caractères dans la barre de recherche. Ensuite, le `SearchRepository`, relié au `MusicRepository`, interroge la base de données afin de récupérer les musiques dont le titre contient cette chaîne.

- **Recherche distante** :  
  Le fonctionnement est un peu moins évident, car la recherche s’effectue directement via l’API. À mesure que l’utilisateur saisit une chaîne, une liste de propositions de musiques apparaît.  
  Le point subtil est que l’utilisateur peut ajouter une musique à la base de données en la mettant en favori. Ainsi, cette musique pourra ensuite être retrouvée via la recherche locale.

---

#### Du côté de l’implémentation

Dans `SearchViewModel`, je combine :
- un `Flow` `query`, qui représente la chaîne actuellement saisie par l’utilisateur,
- et le type de recherche sélectionné (`local` ou `distant`).

Ainsi, dès qu’un de ces deux `Flow` change, les propositions de musiques sont automatiquement mises à jour.

Avec l’aide de l’IA, j’ai pu comprendre comment implémenter un mécanisme permettant de basculer dynamiquement entre les modes **local** et **distant**.

En résumé :
- en **local**, les données proviennent de la base de données,  
- en **distant**, l’API est appelée afin de récupérer les **10 meilleures propositions**, définies par le endpoint `search` de l’API iTunes.

Extrait du code :

```kotlin
@GET("search")
suspend fun searchTracks(
    @Query("term") term: String,
    @Query("media") media: String = "music",
    @Query("limit") limit: Int = 10
): ITunesResponse
```

### Mardi 23 décembre 2025

Pour le **tri**, j’ai mis en place trois modes jusqu’à présent. L’idée était de rendre le tri fonctionnel et persistant :  

1. **Recent** : mode par défaut, affiche les musiques dans l’ordre d’arrivée ou de popularité.  
2. **Alphanumeric** : tri par ordre alphabétique sur le titre de la musique.  
3. **Favori** : les musiques marquées comme favori apparaissent en premier.

---

#### Composable

Avec l’aide de l’IA, j’ai créé un composable de type **menu déroulant** (`DropdownFilterItem`) qui propose à l’utilisateur de trier la liste selon les trois options ci-dessus. L’utilisateur peut ainsi changer dynamiquement l’ordre des musiques affichées dans `HomeScreen`.

---

#### ViewModel

La logique se situe entièrement dans la classe `MusicViewModel`, où je combine deux `Flow` :

- **Le choix de tri** sélectionné par l’utilisateur dans le composable.  
- **Les données de musiques** envoyées à l’écran `Home`.

Le résultat combiné est filtré et trié selon le choix sélectionné avant d’être exposé à l’UI via un `StateFlow`.

Extrait du code de combinaison dans le ViewModel :

```kotlin
val topTracks: StateFlow<List<MusicTrack>> =
    combine(
        repository.getTopTracks(),
        sortType
    ) { tracks, sort ->
        when (sort) {
            SortType.FAVORITE -> tracks.sortedByDescending { it.isFavorite }
            SortType.ALPHANUMERIC -> tracks.sortedBy { it.title.lowercase() }
            SortType.RECENT -> tracks
        }
    }.stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
```

#### Persistance des choix

Pour la persistance, j’ai utilisé `DataStore` avec l’objet `UserPreferencesKeys`

```kotlin
object UserPreferencesKeys {
    val SORT_TYPE = stringPreferencesKey("sort_type")
}
```

Ce dernier est accédé depuis le repository `UserPreferencesRepository`, qui gère la lecture et l’écriture des préférences locales.

Au lancement du `MusicViewModel` :
- La valeur de tri sauvegardée précédemment est récupérée depuis DataStore.

- La liste des musiques affichée dans HomeScreen est automatiquement triée selon ce choix.

- Tout changement de tri effectué par l’utilisateur est immédiatement sauvegardé, afin d’être restauré au prochain démarrage de l’application.

### Vendredi 26 décembre 2025

J’ai configuré un écran `DetailScreen` pour afficher les détails d’une musique.

Dans cet écran, l’image est mieux affichée. J’ai ajouté également la durée en minutes ainsi qu’un **intent de partage** pour partager la musique. Pour l’instant, je réfléchis à d’autres options pertinentes à ajouter, comme par exemple l’ajout d’une musique dans l’écran **Library**, que je n’ai pas encore utilisé.

Cet écran est ajouté dans le **graphe de navigation**, mais ce n’est pas un écran comme les autres sur lequel on peut scroller librement. Il est simplement appelé lorsqu’on clique sur un élément de la liste.

### Samedi 27 décembre 2025

#### Gestion des rotations d’écran
J’ai utilisé un composable **grille** que j’avais écrit lors du TP de navigation.

À partir du paramètre `LocalConfiguration.current`, j’ai configuré un composable `ViewAdaptive` qui dépend de l’orientation de l’écran et choisit automatiquement entre la vue `ListView` et la vue `GridView`.

J’ai aussi créé un autre **item** plus adapté à la vue `GridView`, qui ne laisse apparaître que l’action **Favori**.

#### Configuration de l’icône de l’application
L’icône est **100 % générée par l’IA**. Je lui ai demandé de générer une icône pour mon application de musique, puis je l’ai configurée dans le projet.

Lors du passage d’une orientation à une autre, comme nous utilisons un **ViewModel**, la recomposition ne déclenche pas un nouvel appel à l’API, car l’API est appelée via le **repository**, lui-même appelé depuis le ViewModel.

### Dimanche 28 décembre 2025

J’ai demandé à ChatGPT comment détecter la connectivité réseau. Il m’a proposé une classe qui expose un `Flow` nommé `isOnline`, que je récupère directement dans les repositories qui en ont besoin, puis dans le ViewModel correspondant.

Ce flow est ensuite utilisé dans le composable principal `MusicApp`, lui-même utilisé dans l’écran `HomeScreen`. De ce fait, lorsque ce flow change, les données sont automatiquement rafraîchies, car le repository `MusicRepository` prend en compte l’état de la connectivité pour fournir les données.

#### Logique
Si la connexion est active, on envoie les données depuis l’API, sinon on utilise les données provenant de la base de données locale.

Un `SnackbarHost` a été ajouté dans le `Scaffold` afin d’informer l’utilisateur, quel que soit l’écran, lorsque la connexion est coupée ou rétablie.

### Lundi 29 Décembre 
### Mise en place de l’exportation des favoris

Pour exporter des favoris au format `json`, j’ai mis en place une méthode dédiée dans le repository, permettant à l’utilisateur d’exporter ses musiques favorites vers un emplacement choisi sur l’appareil.
#### Idée générale
La fonction `exportFavoritesToJson(uri: Uri)` repose sur le **Storage Access Framework (SAF)** d’Android. Cela permet à l’utilisateur de choisir explicitement où enregistrer le fichier (par exemple dans *Downloads*), sans avoir besoin de permissions sensibles liées au stockage. J'ai fait ce choix à cause d'un problème que j'ai rencontré précédemment concernant l'accès à au storage.

#### Récupération des données
Les musiques favorites sont récupérées depuis la base de données locale via :
- un accès direct au `TrackDao`,
- une conversion des entités de la base de données vers le modèle métier `MusicTrack`.

#### Sérialisation en JSON
Pour la conversion des données en JSON, j’ai utilisé la bibliothèque **Moshi** avec :
- `KotlinJsonAdapterFactory` pour une bonne prise en charge des data classes Kotlin,
- un `JsonAdapter` typé pour une liste de `MusicTrack`.

Le JSON est généré avec une indentation afin d’être lisible et facilement réutilisable.

#### Écriture du fichier
Le contenu JSON est ensuite écrit dans le fichier grâce à un `OutputStream` obtenu depuis le `ContentResolver` et l’`Uri` fourni.  

#### Avantages de cette approche
- Aucune permission de stockage sensible requise.
- Fichier JSON portable et lisible.
- Fonctionnalité robuste et facilement extensible pour un futur import des favoris.

Cette implémentation répond ainsi au cahier des charges concernant l’export des favoris au format JSON, tout en restant sécurisée et conforme aux recommandations Android.

### 30 Décembre 2025
Je réperais, les informations que le cahuer de charges exigait et les mettait en place.
Commme j'avais déja implémenter les exportations de favori, j'ai ajouter l'importation des favori

Après je me suis concentré sur la doncumentation en faisant les diagrammes de packages et de classes et les diagrammmes de Séquences.

J'en ai fait deux pour les diagrammes de séquence parce que j'ai Juger, Pour deux Viewmodels indépendamts cela en valait le coup.

### 31 Décembre 2025
J'ai fini par tout rédiger sur la documentation, j'ai fait des mises en formes de quelques composantes à l'aide l'IA.
Générer l'apk, faire la Démo.

**NB: Concernant le nombre de commit demandé dans le cahier de charges, je n'était pas au courant, moi j'aime faire des commit que lorsqque cela focntionne, sinon Vous pourriez voir dans le journal tout ce que j'ai fait**