# Gift Allocator (Scala)

**Requirements:** JDK 17+ (`java -version`) and [sbt](https://www.scala-sbt.org) 2.x (`sbt --version`); sbt
downloads Scala 3 itself. The first run downloads the dependencies and takes a minute.

Run from this folder:

```
sbt test   # the approval test (munit + ApprovalTests)
sbt run    # Main.scala, the old delivery log
```

## Files

- `src/main/scala/com/christmastown/gifts/GiftAllocator.scala`: the legacy engine.
- `src/main/scala/com/christmastown/gifts/Main.scala`: the delivery log.
- `src/test/scala/com/christmastown/gifts/GiftAllocatorApprovalSuite.scala`: the approval test (ApprovalTests +
  munit). The library is wired, the report is empty: what goes in it is up to you.
- `src/test/scala/com/christmastown/gifts/ApprovalSuite.scala`: plumbing that lets ApprovalTests (a Java library)
  name the files of a munit test. Nothing to change there.

## Approving

The first `sbt test` fails: there is no baseline yet. ApprovalTests writes one file next to the test, in
`src/test/scala/com/christmastown/gifts/`:

- `GiftAllocatorApprovalSuite.allocation_matches_approved_baseline.received.txt`: what your report shows today.

There is no `.approved.txt` yet: nothing is approved. A diff tool may open. Read the received file, check it against
what you traced by hand, then approve it by renaming it to
`GiftAllocatorApprovalSuite.allocation_matches_approved_baseline.approved.txt`. Run `sbt test` again: green. The
received files are ignored by git.

---

# Répartiteur de cadeaux (Scala)

**Prérequis :** JDK 17+ (`java -version`) et [sbt](https://www.scala-sbt.org) 2.x (`sbt --version`) ; sbt télécharge
Scala 3 tout seul. Le premier lancement télécharge les dépendances et prend une minute.

À lancer depuis ce dossier :

```
sbt test   # le test d'approbation (munit + ApprovalTests)
sbt run    # Main.scala, l'ancien journal de livraison
```

## Fichiers

- `src/main/scala/com/christmastown/gifts/GiftAllocator.scala` : le moteur historique.
- `src/main/scala/com/christmastown/gifts/Main.scala` : le journal de livraison.
- `src/test/scala/com/christmastown/gifts/GiftAllocatorApprovalSuite.scala` : le test d'approbation (ApprovalTests +
  munit). La bibliothèque est branchée, le rapport est vide : à vous de décider ce qu'il contient.
- `src/test/scala/com/christmastown/gifts/ApprovalSuite.scala` : la tuyauterie qui permet à ApprovalTests (une
  bibliothèque Java) de nommer les fichiers d'un test munit. Rien à y changer.

## Approuver

Le premier `sbt test` échoue : il n'y a pas encore de référence. ApprovalTests écrit un fichier à côté du test, dans
`src/test/scala/com/christmastown/gifts/` :

- `GiftAllocatorApprovalSuite.allocation_matches_approved_baseline.received.txt` : ce que montre votre rapport
  aujourd'hui.

Il n'y a pas encore de `.approved.txt` : rien n'est approuvé. Un outil de diff peut s'ouvrir. Lisez le fichier
received, comparez-le à ce que vous avez calculé à la main, puis approuvez-le en le renommant en
`GiftAllocatorApprovalSuite.allocation_matches_approved_baseline.approved.txt`. Relancez `sbt test` : vert. Les
fichiers received sont ignorés par git.
