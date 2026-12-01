![Jour 02 : Trois services, un seul train](img/card-fr.webp)

# Jour 02 : Trois services, un seul train

## Le scénario

Alberon, le nouveau CTO, veut moderniser la logistique de Xmas Town. Avant tout nouveau système, il lui faut un vrai
**modèle du domaine**, et personne en ville n'en a jamais écrit. Chaque service se contente de remplir son propre
formulaire.

Il vous remet trois documents, tous à propos du train en bois d'un même enfant, venus de trois services : le Bureau
des lettres (*Letter Office*), l'Atelier 3 (*Workshop 3*) et l'Expédition (*Dispatch*). Ils suivent le train à
travers la ville, dans l'ordre : le Bureau des lettres lit la lettre, l'Atelier 3 fabrique le train, l'Expédition le
livre.

Les services emploient les mêmes mots pour des choses différentes, et des mots différents pour la même chose. Alberon
refusera un modèle qui recopie les formulaires. Il en veut un qui parle la langue de toute la ville.

**L'exigence est simple :**
> Modélisez ce dont parlent les trois documents, et donnez à chaque concept un seul nom, qui ne veut dire qu'une
> seule chose.

## Votre mission (30 minutes)

**Lisez les formulaires** → **Modélisez et notez vos décisions**

- Il n'y a pas encore de code : un projet vide par stack, et les trois documents dans `documents/`.
- Votre modèle ne contient que des données : des classes sans comportement, sans tests.
- À côté, un `GLOSSARY.md` : pour chaque terme, ce qu'il veut dire, ce qu'il n'est pas, et quels mots des services
  il remplace.
- Les noms, c'est vous qui les choisissez.
- **Le piège :** chaque document se lit très bien seul, et les mots ne se heurtent qu'une fois les trois réunis dans
  un seul modèle. Quand deux noms se heurtent, de quoi le métier parle-t-il vraiment ?

## Indices (si vous bloquez)

<details><summary>Indice 1</summary>

Prenez un mot qui apparaît dans deux documents. Désigne-t-il la même chose les deux fois ?
</details>

<details><summary>Indice 2 : les questions d'Alberon</summary>

Votre modèle et votre glossaire doivent y répondre sans « ça dépend du service » :
- Un employé tape `88231`. Qu'obtient-il ?
- Combien de trains l'Atelier 3 a-t-il fabriqués, et pour combien d'enfants ?
- Quel est le statut du souhait de Mia ?
</details>

## Comment jouer

1. **Ouvrez le code avec ou sans votre agent :** Alberon n'aime guère l'IA : c'est vous qui décidez du sens de chaque
   terme. Si vous utilisez un agent, donnez-lui votre définition et demandez-lui quels mots gardent deux sens.
2. **Faites le défi** en 30 minutes.
3. **Postez sur [Discord](https://discord.gg/qEVTkqD4E)** le mot qui vous a donné le plus de fil à retordre, ce que
   vous avez décidé qu'il veut dire, et ce que vous en retenez.
4. **Comparez** votre glossaire avec celui des autres crafters.

## Pour démarrer

[Java](../../exercises/day02/java/README.md) · [C#](../../exercises/day02/csharp/README.md) · [Kotlin](../../exercises/day02/kotlin/README.md) ·
[TypeScript](../../exercises/day02/typescript/README.md) · [Python](../../exercises/day02/python/README.md) · [Rust](../../exercises/day02/rust/README.md) ·
[Scala](../../exercises/day02/scala/README.md)
