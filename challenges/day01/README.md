![Jour 1 : le répartiteur de cadeaux qui n'arrêtait pas de casser](img/card-fr.webp)

# Jour 1 : le répartiteur de cadeaux qui n'arrêtait pas de casser

## Le scénario

Vous héritez du **moteur de répartition des cadeaux** de Xmas Town. C'est lui qui décide combien de cadeaux
reçoit chaque enfant le soir de la livraison : à partir du prénom, de l'âge et de la présence sur la liste des enfants
sages, il renvoie un nombre de cadeaux.

Le code « marche » et il continue de fonctionner depuis des années. Mais depuis 6 mois, l'équipe a demandé à un assistant IA de « le nettoyer ». À chaque fois, le résultat *semblait meilleur* mais **a cassé Noël en préproduction.** Six tentatives. Six rollbacks.

Alberon, le nouveau CTO, ne lui fait pas plus confiance que vous. Il a tiré ce rapport des livraisons de l'an dernier
(c'est ce qu'affiche le journal de livraison) et l'a laissé sur votre bureau :

```
ALLOC|Carol|20|0|1
ALLOC|Alice|20|1|3
ALLOC|Bob|20|0|1
TOTAL|5
```

Son post-it : *« Ceci n'est pas un test. Je veux une vraie suite de tests avant que quiconque touche à ce code. _ A. »*

**L'exigence est simple :**
> Rendez le répartiteur lisible en moins d'une minute pour une nouvelle recrue, sans changer un seul nombre de cadeaux.

**ATTENTION :** Timmy est le fils du maire et il reçoit le double. Ne touchez pas à ce double, à moins de vouloir
l'expliquer au maire le matin de Noël.

## Votre mission (22 minutes)

**Lisez le code** → **Figez le comportement** → **Refactorez** → **Vérifiez**

- Le test d'approbation est branché et son rapport est vide : à vous de décider ce qu'il contient.
- Gardez la signature de la méthode de répartition.
- **Le piège :** le rapport fonctionne en production malgré l'état du code et de ses commentaires. Comment pouvez-vous
  garantir que votre refactoring n'a rien cassé ?

## Indices (si vous bloquez)

<details><summary>Indice 1</summary>

Un test vert avec un rapport vide ne prouve rien. Un test avec trois enfants non plus.
</details>

<details><summary>Indice 2</summary>

La couverture de code peut vous aider : lancez votre test avec et regardez ce que vos cas n'atteignent jamais.
</details>

## Comment jouer

1. **Ouvrez le code sans votre agent.**
2. **Faites le défi** en 22 minutes.
3. **Postez sur [Discord](https://discord.gg/qEVTkqD4E)** comment vous avez fait et ce que vous en retenez.
4. **Comparez** votre solution avec celle des autres crafters.

## Pour démarrer

[Java](../../exercises/day01/java/README.md) · [C#](../../exercises/day01/csharp/README.md) · [Kotlin](../../exercises/day01/kotlin/README.md) · [TypeScript](../../exercises/day01/typescript/README.md) · [Python](../../exercises/day01/python/README.md) · [Rust](../../exercises/day01/rust/README.md) · [Scala](../../exercises/day01/scala/README.md)
