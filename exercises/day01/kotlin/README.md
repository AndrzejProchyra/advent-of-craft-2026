# Gift Allocator (Kotlin)

**Requirements:** JDK 21+ (`java -version`). Gradle comes with the wrapper.

Run from this folder (on Windows, `gradlew.bat` instead of `./gradlew`):

```
./gradlew test   # the approval test
./gradlew run    # Main.kt, the old delivery log
```

## Files

- `src/main/kotlin/com/christmastown/gifts/GiftAllocator.kt`: the legacy engine.
- `src/main/kotlin/com/christmastown/gifts/Main.kt`: the delivery log.
- `src/test/kotlin/com/christmastown/gifts/GiftAllocatorApprovalTest.kt`: the approval test (ApprovalTests + JUnit 5).
  The library is wired, the report is empty: what goes in it is up to you.

## Approving

The first `./gradlew test` fails: there is no baseline yet. ApprovalTests writes two files next to the test, in
`src/test/kotlin/com/christmastown/gifts/`:

- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.received.txt`: what your report shows today.
- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.approved.txt`: empty, nothing approved yet.

A diff tool may open to show them side by side. Read the received file, check it against what you traced by hand,
then approve it by replacing the content of the `.approved.txt` file with the `.received.txt` one (or rename the
received file over it). Run `./gradlew test` again: green. The received files are ignored by git.

---

# Répartiteur de cadeaux (Kotlin)

**Prérequis :** JDK 21+ (`java -version`). Gradle est fourni par le wrapper.

À lancer depuis ce dossier (sous Windows, `gradlew.bat` au lieu de `./gradlew`) :

```
./gradlew test   # le test d'approbation
./gradlew run    # Main.kt, l'ancien journal de livraison
```

## Fichiers

- `src/main/kotlin/com/christmastown/gifts/GiftAllocator.kt` : le moteur historique.
- `src/main/kotlin/com/christmastown/gifts/Main.kt` : le journal de livraison.
- `src/test/kotlin/com/christmastown/gifts/GiftAllocatorApprovalTest.kt` : le test d'approbation (ApprovalTests +
  JUnit 5). La bibliothèque est branchée, le rapport est vide : à vous de décider ce qu'il contient.

## Approuver

Le premier `./gradlew test` échoue : il n'y a pas encore de référence. ApprovalTests écrit deux fichiers à côté du
test, dans `src/test/kotlin/com/christmastown/gifts/` :

- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.received.txt` : ce que montre votre rapport aujourd'hui.
- `GiftAllocatorApprovalTest.allocationMatchesApprovedBaseline.approved.txt` : vide, rien n'est encore approuvé.

Un outil de diff peut s'ouvrir pour les montrer côte à côte. Lisez le fichier received, comparez-le à ce que vous
avez calculé à la main, puis approuvez-le en remplaçant le contenu du fichier `.approved.txt` par celui du
`.received.txt` (ou renommez le received par-dessus). Relancez `./gradlew test` : vert. Les fichiers received sont
ignorés par git.
