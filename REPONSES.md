# TP noté : le centre de tri – réponses

Nom et prénom : Oumayma Mhiri

Numéro d'étudiant :0910020262131

Les questions 3, 5, 6, 12, 13, 14, 18 et 20 se font dans le code. Écrire ici les réponses aux autres questions, avec vos mots.
Les dessins peuvent être faits à la main : mettre leur photo dans le dossier `reponses/`, puis l'ajouter ici,
par exemple `![question 2](reponses/question-2.jpg)`.

## Partie 1 – Compter les colis

### Question 1

| Lancement | Total obtenu | Total attendu |
|-----------|--------------|---------------|
| 1         |    1740192          |     2000000          |
| 2         |    1648969          |      2000000         |
| 3         |     1697929         |       2000000        |

### Question 2
| Temps | trieur-0 | trieur-1 | compte d'Albi |
|-------|-----------|---------|---------------|
| t1 | lit ancien = 5 | | 5 |
| t2 | | lit ancien = 5 | 5 |
| t3 | écrit 6 | | 6 |
| t4 | | écrit 6 | 6 |
Deux colis sont comptés mais le total n'augmente que de 1 : une mise à jour est perdue.

### Question 4
Les verrous d'Albi et de Lyon sont deux objets différents, donc les deux trieurs ne s'attendent pas.
Avec `synchronized` sur `ajouter` et `get`, il n'y aurait qu'un verrou (`this`) : le trieur de Lyon
attendrait que celui d'Albi ait fini.
## Partie 2 – Le tapis roulant
### Question 7
<img width="1435" height="92" alt="Capture d&#39;écran 2026-12-27 214708" src="https://github.com/user-attachments/assets/0f21548c-3c01-447e-b039-97673c50c478" />
1. Camion en attente : le tapis est plein (8/8), il est dans wait() de deposer.
2. Camion terminé : le trieur a libéré des places, le camion a posé son dernier colis.
   Trieur waiting : le tapis est vide et ouvert, il est dans wait() de prendre.
3. Trieurterminated : fermer() l'a réveillé, prendre() a renvoyé null, run() est fini.


### Question 8
Après un réveil, la condition peut être de nouveau fausse : il faut la tester à nouveau.
Le tapis est vide, les deux trieurs attendent. Le camion pose un colis et appelle notifyAll().
Le trieur-0 reprend le verrou et prend le colis. Le trieur-1 reprend ensuite le verrou : avec un `if`,
il ne revérifie pas que le tapis est vide. Un retrait direct lancerait NoSuchElementException ; dans mon
code, il renverrait null et le trieur-1 s'arrêterait alors que le tapis est encore ouvert.
### Question 9
<img width="1533" height="115" alt="Capture d&#39;écran 2026-12-27 215357" src="https://github.com/user-attachments/assets/1bb49a39-a01f-4eba-a88b-806cf541248e" />

Sans notifyAll() dans fermer(), un trieur déjà dans wait() sur un tapis vide n'est jamais réveillé.
Il reste WAITING, le join() de main ne finit pas et le programme ne se termine pas. Si aucun trieur
n'attend au moment de la fermeture, le programme peut quand même se terminer.
### Question 10
Fermeture juste après le démarrage des camions : un camion qui appelle deposer() ensuite reçoit une
IllegalStateException et s'arrête. Presque tous les colis manquent.

Attente des trieurs avant fermer() : les trieurs attendent la fermeture, et main attend les trieurs.
fermer() n'est jamais appelée, le programme reste bloqué.
## Partie 3 – Les chariots et les quais

### Question 11


Le compteur cesse d'augmenter : des chariots réservent chacun un quai puis attendent un quai réservé
par un autre, en cercle. C'est un interblocage (deadlock).
### Question 15
finally libère le quai même si une exception ou un return fait sortir de la méthode.
Exemple : un chariot qui a réservé le quai de départ est interrompu pendant Thread.sleep(2).
InterruptedException est lancée et, sans finally, le quai de départ resterait réservé pour toujours.
### Question 16
<img width="667" height="220" alt="Capture d&#39;écran 2026-12-27 215543" src="https://github.com/user-attachments/assets/2fad822d-1924-45fe-a1af-2958b2ffe3cc" />
<img width="1362" height="248" alt="Capture d&#39;écran 2026-12-27 215602" src="https://github.com/user-attachments/assets/96dd3a00-9830-491d-8054-1a58fef34333" />
En théorie, oui : un chariot pourrait toujours trouver un quai occupé et ne jamais réussir. C'est la
famine. L'attente au hasard évite que les chariots réessaient tous en même temps et se gênent encore
à chaque fois
## Partie 4 – La grille des tarifs
### Question 17
<img width="1398" height="120" alt="Capture d&#39;écran 2026-12-27 215728" src="https://github.com/user-attachments/assets/03f38f63-5bff-4d1c-bb01-f87d7f5dd427" />

### Question 19
<img width="1398" height="120" alt="Capture d&#39;écran 2026-12-27 215728" src="https://github.com/user-attachments/assets/03f38f63-5bff-4d1c-bb01-f87d7f5dd427" />
Avec synchronized, un seul trieur lit à la fois. Avec le verrou lecture / écriture, les deux trieurs
lisent ensemble, donc il y a presque deux fois plus de lectures.
Changements de grille Avec synchronized, le directeur est en
concurrence avec les trieurs, qui peuvent reprendre le verrou avant lui. Avec le verrou lecture /
écriture, quand le directeur attend en tête de file, les nouveaux lecteurs patientent, il passe donc
plus vite.
## Partie 5 
<img width="1447" height="256" alt="Capture d&#39;écran 2026-12-27 215918" src="https://github.com/user-attachments/assets/e4976b6c-ab85-4604-ba94-8b75c100c82f" />

<img width="805" height="177" alt="Capture d&#39;écran 2026-12-27 215927" src="https://github.com/user-attachments/assets/88b702d0-32bd-4dfa-bb1f-c57f22126d30" />
nbr de coeurs: 8
Avec plusieurs threads, les tranches sont calculées en même temps sur des cœurs différents. Au-delà du
nombre de cœurs, les threads se partagent les mêmes cœurs, donc la durée ne baisse plus (la mémoire et
la gestion des threads limitent aussi le gain).

### Question 22

Pour 1 000 colis le calcul est très court. Créer le pool et ses threads, soumettre les tâches et
attendre les résultats coûte plus de temps que le calcul lui-même.
### Question 23

get() bloque jusqu'à la fin de la tâche. La tâche suivante n'est donc soumise qu'après la fin de la
précédente : une seule tâche travaille à la fois. Il faut tout soumettre, puis appeler les get().

### Question 24

Les tâches ne font que lire le tableau et personne ne le modifie pendant le calcul. Chaque tâche a ses
propres variables locales. Le tableau est rempli avant submit(), les threads voient donc ses valeurs.
