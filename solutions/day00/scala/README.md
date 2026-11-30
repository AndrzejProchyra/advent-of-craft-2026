# Town Wiring (Scala)

**Requires / Nécessite:** JDK 17+ and / et [sbt](https://www.scala-sbt.org) 2.x (it downloads Scala 3 itself / il télécharge Scala 3 tout seul)

```bash
sbt test
```

The first run downloads the dependencies and takes a minute / Le premier lancement télécharge les dépendances et prend une minute.

Tests / Tests : `src/test/scala/com/christmastown/wiring/FindTheControlCenterSuite.scala` (munit). The wiring starts in / Le câblage commence dans : `src/main/scala/com/christmastown/wiring/Town.scala`. A failure shows `obtained` (what the town sent back) and `expected` / Un échec affiche `obtained` (ce que la ville a renvoyé) et `expected` (ce que le test attend).
