# TP n°2 : Pratique git

Dans ce TP, vous allez mettre en pratique les branches dans l’outil de gestion de version git.

L’exercice consiste à faire un programme a plusieurs en parallèle en utilisant les branches et le merge de git.
Nous vous imposons des contraintes qui sont existantes dans certains projets du « monde réel » (ex : projets open-source) et qui ont pour but de vous donner une expérience des commandes git.

## Règles du jeu

 - Le projet est à faire par groupe de 4 (éventuellement 5, exceptionnellement 3) ;
 - Deux membres d’un groupe ne peuvent pas être voisins (pour rendre la communication directe plus difficile) ;
 - Vous ne pouvez pas communiquer oralement ;
 - Le projet est décomposé en plusieurs petites parties qui seront implémentées dans des méthodes différentes ;
 - Chaque membre du groupe travaillera sur sa propre branche puis fusionnera son travail (*merge*) sur la branche commune (master) ;
 - Vous ferez des commits et des push le plus souvent possible ;
 - Il y aura des conflits, c’est normal et cela fait parti de l’exercice.

 ## Mise en place

 ### Formation du groupe

Inscrivez au tableau votre nom sur un groupe en veillant bien à respecter les contraintes de taille et de voisinage.
|n°|    A    |    B    |    C    |    D    |   (E)   |
|--|---------|---------|---------|---------|---------|
|1 | Gael    | Leo     | Axelle  | Ylies   |         |
|2 | ...     | ...     | ...     | ...     | ...     |

 ### Configuration Git

Attention, toutes les opérations concernant votre dépôt local sont à réaliser en ligne de commande. Celles qui concernent le dépôt distant sont réalisées via l'interface web de gitlab.

- Le membre A (et uniquement lui) crée une divergence (*fork*) du projet https://gitlab.univ-lille.fr/r3.04/felixthecat.git de visibilité interne
- Le membre A octroie les droits de propriétaire du projet aux membres B, C, D et E.
- **Tous** les membres du projet clônent **sur leur session** le projet **du groupe** (le *fork*), de manière à pouvoir faire des push par la suite sur le bon dépôt distant sans étape de configuration.
- **Tous** les membres du projet créent **localement** une branche à leur nom et se positionnent dessus
```
git branch <nom-de-votre-branche>
git checkout <nom-de-votre-btranche>
```


### Configuration IDE JavaFX

Ce TP va s'appuyer sur la bibliothèque JavaFX.
Cette *library* devrait déjà être présente sur les machines de TP dans /home/public/javafx-sdk-17.0.2.
Ci-dessous vous trouverez des consignes pour configurer Eclipse ou VS Code afin d'utiliser JavaFX sur celui-ci. Si vous utilisez un autre IDE, vous devriez savoir le configurer par vous même.

#### Configuration pour Eclipse

Si vous utilisez Eclipse :

-  Créez une librairie « utilisateur » dans Eclipse : Window > Preferences > Java > Build path > User libraries > New…
Appelez la « javaFX » ;
 - Dans la bibliothèque créée, ajouter des « External JARs », selectionnez tous les jar de JavaFX dans le répertoire « /home/public/javafx-sdk-17.0.2/lib » (ou là ou vous avez décompressé l’archive) ;
- Importez le projet que vous avez cloné dans Eclipse ;
- Son build path attend déjà une librairie « utilisateur » nommée  « javaFX». (À VOIR !)

Le programme devrait maintenant s’exécuter et afficher une fenêtre vide.

 #### Configuration pour VS Code

Si vous utilisez VS Code :

L'utilisation de JavaFX nécessite d'adapter les fichiers de configuration du .vscode
À ce sujet, voir [cette page réalisée par Géry](https://gitlab.univ-lille.fr/gery.casiez/javafxvscodeconfig/-/blob/main/.vscode/launch.json)



## Utilisation de git

### Premier push

Créez les méthodes demandées dans Felix.java. Voici un exemple du résultat attendu. La qualité esthétique importe peu, c’est l’exercice git qui est important.

<a>![](doc/felix.png)</a>

Chaque étudiant doit implémenter une méthode différente (un étudiant fait *drawHead*, un autre fait *drawEyes*, …). Dès que la première version est terminée, faites immédiatement un commit sur votre branche avec un message significatif
```
git commit -a -m "premiere implementation de …"
```
Puis faites un push (*git push*), vous devriez avoir une erreur, car votre branche n’existe pas sur le dépôt distant (remote).

### Merge
Tous les membres d’une equipe doivent récupérer les modifications de leurs camarades. Dans la « vraie vie » une seule personne pourrait faire le travail pour tous, ici, et pour apprendre à le faire, tout le monde fera le même travail en parallèle.

Donc commencez par :

```
git pull
```

Naviguez entre les branches
```
git checkout <autre-branche>
``` 
pour vérifier que le fichier Felix.java contient bien du code différent dans chaque branche.

Faites ensuite un merge dans la branche commune (master)
```
git checkout master
git merge <votre-branche>
```

Il ne devrait pas y avoir de conflit à ce stade (si personne n’a fait de push avant votre pull). Votre branche master devrait être un commit en avance de la branche du dépôt commun.

```
git push
```

Au besoin, résolvez les conflits (v. ci-dessous).  Répétez les merges jusqu’à ce que tous le monde ait tout le code.

### Conflits

En cas de conflit dans un *merge*, il faut ouvrir le fichier avec un conflit (ici : Felix.java) et intégrer à la main les différentes versions. Git ne peut pas décider tout seul ce qu’il convient de faire.
Vous pouvez travailler avec un éditeur de texte simple, ou avec un outil graphique (Eclipse, Meld, …). Essayez les deux pour voir et comprendre comment faire.
Il faut donc d’abord modifier le fichier « à la main » (décider quoi garder ou comment fusionner les différentes modifications), puis refaire un commit (un message de merge par défaut devrait vous être proposé).

### Replacement
Il peut y avoir des erreurs de placement des éléments. Faites une rotation des méthodes entre les participants (celui qui à fait la tête s’occupe des yeux, celui qui a fait les yeux s’occupe des oreilles,…) pour améliorer les positionnements.

## Pull/Merge Request
Vous devez maintenant intégrer votre code en utilisant un autre mécanisme : la Pull/Merge Request.
Commencez par apporter chacun une modification au code dans votre branche personnelle. Par exemple vous pouvez ajouter une souris avec les méthodes pour dessiner le corps, l’oreille, le nez, et l’œil (ou bien ajoutez au chat un chapeau, un nœud papillon, un nez, une bouche, un cigare,…).

<a>![](doc/mouse.png)</a>


Faites un commit et un push de vos modifications sur votre branche.

Dans gitlab allez sur le menu des « merge requests » (« Pull request » dans github) pour créer une nouvelle demande.

<a>![](doc/merge-request-menu.png)</a>

Indiquez votre branche (à merger dans master) et lancez la comparaison.

<a>![](doc/merge-request.png)</a>


Demandez à un autre membre du groupe d’approuver votre requête (normalement après avoir vérifié que le code est correct). (Chacun devrait à tour de rôle approuver et merger une Merge Request).

<a>![](doc/merge-approval2.png)</a>

Finalement, la requête peut être mergée. Attention à ne pas détruire votre branche dans ce cas.

<a>![](doc/merge-approval.png)</a>


Dans d’autres cas, on peut faire par exemple une branche pour corrigé un bug, et si la Pull/Merge Request est approuvée, on pourra détruire immédiatement cette branche.