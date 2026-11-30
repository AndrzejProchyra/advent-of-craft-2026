# Gift Allocator (Java)

**Requirements:** JDK 21+ (`java -version`), Maven 3.9+ (`mvn -v`).

Run from this folder:

```
mvn test                  # the approval test
mvn -q compile exec:java  # Main, the old delivery log
```

## Files

- `src/main/java/com/christmastown/gifts/GiftAllocator.java`: the legacy engine.
- `src/main/java/com/christmastown/gifts/Main.java`: the delivery log.
- `src/test/java/com/christmastown/gifts/GiftAllocatorApprovalTest.java`: the approval test (ApprovalTests + JUnit 5).
  The library is wired, the report is empty: what goes in it is up to you.

## Approving

The first `mvn test` fails: there is no baseline yet. ApprovalTests writes two files next to the test, in
`src/test/java/com/christmastown/gifts/`:

- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.received.txt`: what your report shows today.
- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.approved.txt`: empty, nothing approved yet.

A diff tool may open to show them side by side. Read the received file, check it against what you traced by hand,
then approve it by replacing the content of the `.approved.txt` file with the `.received.txt` one (or rename the
received file over it). Run `mvn test` again: green. The received files are ignored by git.

---

# Répartiteur de cadeaux (Java)

**Prérequis :** JDK 21+ (`java -version`), Maven 3.9+ (`mvn -v`).

À lancer depuis ce dossier :

```
mvn test                  # le test d'approbation
mvn -q compile exec:java  # Main, l'ancien journal de livraison
```

## Fichiers

- `src/main/java/com/christmastown/gifts/GiftAllocator.java` : le moteur historique.
- `src/main/java/com/christmastown/gifts/Main.java` : le journal de livraison.
- `src/test/java/com/christmastown/gifts/GiftAllocatorApprovalTest.java` : le test d'approbation (ApprovalTests +
  JUnit 5). La bibliothèque est branchée, le rapport est vide : à toi de décider ce qu'il contient.

## Approuver

Le premier `mvn test` échoue : il n'y a pas encore de référence. ApprovalTests écrit deux fichiers à côté du test,
dans `src/test/java/com/christmastown/gifts/` :

- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.received.txt` : ce que montre ton rapport aujourd'hui.
- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.approved.txt` : vide, rien n'est encore approuvé.

Un outil de diff peut s'ouvrir pour les montrer côte à côte. Lis le fichier received, compare-le à ce que tu as
calculé à la main, puis approuve-le en remplaçant le contenu du fichier `.approved.txt` par celui du `.received.txt`
(ou renomme le received par-dessus). Relance `mvn test` : vert. Les fichiers received sont ignorés par git.
