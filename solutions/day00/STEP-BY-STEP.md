# Jour 0 : le test d'Alberon

Rien à construire aujourd'hui, et rien à réparer. Suivez un signal dans du code inconnu et vérifiez vos hypothèses
avec des tests. Vous verrez à quel point des noms et des commentaires trompeurs peuvent vous ralentir.
Les exemples ci-dessous sont en Java.

## Étape 1 : partir du test vert

```java
assertEquals("barn", Town.send("14:00").landedAt());
```

Vous avez un signal à suivre. `Town` vous dit où les pompes l'envoient d'abord :

```java
ClockTower clockTower = new ClockTower(bakery, barn);
return new WaterPumps(clockTower);
```

*Pourquoi :* un test qui passe vous donne un point de départ connu. Suivez ce signal, un relais à la fois.

## Étape 2 : lire ce que fait l'horloge, pas ce qu'elle dit

```java
// Main hub: every system in town reports here.
public class ClockTower implements Node {
```

```java
        Signal stamped = signal.stamped("NUT");
        if (afterCurfew(stamped.sentAt())) {
            return nightLine.receive(stamped);
        }
        return dayLine.receive(stamped);
```

Ce n'est pas un hub, c'est un aiguillage. De jour, le signal va droit à la grange, et la grange, c'est la classe
`ControlCenter` :

```java
// Santa's control center: the status board in the workshop barn.
public class ControlCenter implements Node {
```

C'est le centre de contrôle du Père Noël. Son code, `NUTMEG`, n'ouvre pas la porte d'Alberon.

*Pourquoi :* un nom ou un commentaire peut vous envoyer dans la mauvaise direction. Dans les sources Java de départ,
« Alberon » n'apparaît que dans le test ; cela ne veut pas dire que son bureau n'existe pas.

## Étape 3 : suivre la ligne de nuit

Après le couvre-feu, l'horloge passe le signal à la boulangerie :

```java
        if (!time.isBefore(OVENS_LIT) && time.isBefore(FIRST_LOAVES)) {
            return delivery.receive(signal.stamped("CRA").relabel("bread-order"));
        }
        return fallback.receive(signal);
```

Il faut remplir les deux conditions : le couvre-feu à l'horloge (de 22:00 à 06:00 exclu), puis les horaires des fours
à la boulangerie (de 03:00 à 06:00 exclu). À `23:40`, seule la première condition est remplie : le signal passe
par la poste et revient à la grange.

*Pourquoi :* l'heure choisie détermine le trajet que vous voyez. Un signal arrivé à la grange ne dit pas où vont tous
les autres.

- ⚠ **Tenter toutes les heures une à une.** Vous pouvez trouver une heure qui marche sans comprendre pourquoi.
  Suivez les branches pour pouvoir expliquer le trajet aussi.

## Étape 4 : interroger le code avec un test

Vérifiez ce détour nocturne avec un test à vous :

```java
    @Test
    void a_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() {
        assertEquals("barn", Town.send("23:40").landedAt());
    }
```

Gardez ce test pour conserver ce que vous avez appris. Puis mettez `WHEN` à `04:00` et relancez les tests de départ.
Dans `Town`, le relais `delivery` de la boulangerie est la vieille tonnellerie. Posez un point d'arrêt dans sa méthode
`receive` et suivez le signal `bread-order` jusqu'au `return` :

```java
// Barrel storage in the backstreet. Unused.
public class OldCooperage implements Node {
```

```java
        // A. - temporary, until 1 December
        Signal stamped = signal.stamped(unseal("PXRE"));
        return new Delivery("old-cooperage", unseal("Nyoreba"), String.join("", stamped.stamps()));
```

« Unused », vraiment ? Évaluez `unseal("Nyoreba")` dans le débogueur : vous obtenez `Alberon`.
Son nom était brouillé, d'où l'absence de résultat en cherchant dans les relais.

*Pourquoi :* un petit test permet de vérifier une hypothèse rapidement et de garder le résultat pour la personne suivante.

- **Variante :** décodez à la main (ROT13 : décalez chaque lettre de 13 places dans l'alphabet, en revenant au début
  après Z). Ça marche aussi ; suivez le trajet pour comprendre comment le signal arrive là.

## Étape 5 : remplir les blancs

Avec `WHEN` à `04:00`, le test qui attend `Alberon` passe. Toute heure au format `HH:mm` de `03:00` à `05:59` convient.
Le test du code de la porte échoue encore et affiche la valeur à renseigner :

```
expected: <???> but was: <NUTCRACKER>
```

Mettez `NUTCRACKER` à la place de `???` et relancez : les quatre tests doivent passer, y compris celui que vous avez ajouté.
Seul le fichier de test change : le câblage reste tel quel. Vous pouvez maintenant saisir le code dans le test d'Alberon sur le site.

- **Facile à confondre :** `bread-order` est l'étiquette du signal. Gardez `Alberon` comme valeur attendue de `signedBy()`.

## Vous devriez arriver à

```java
package com.christmastown.wiring;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// Alberon: "The wiring is old. Don't fix it, don't trust its comments.
//           Find when a signal from the pumps reaches my office, then read what my door says."
class FindTheControlCenterTest {

    // The clock tower sends night signals to the bakery, which passes them on only while its ovens are lit (03:00 to 06:00).
    private static final String WHEN = "04:00";

    @Test
    void a_signal_sent_at_two_in_the_afternoon_lands_at_the_barn() {
        assertEquals("barn", Town.send("14:00").landedAt());
    }

    @Test
    void a_signal_sent_WHEN_reaches_alberon() {
        assertEquals("Alberon", Town.send(WHEN).signedBy());
    }

    @Test
    void the_door_code_is() {
        assertEquals("NUTCRACKER", Town.send(WHEN).doorCode());
    }

    @Test
    void a_signal_sent_after_curfew_but_before_the_ovens_still_lands_at_the_barn() {
        assertEquals("barn", Town.send("23:40").landedAt());
    }
}
```

## Partagez votre expérience

- Quel nom ou commentaire vous a piégé ?
- Qu'est-ce qui vous a donné confiance dans le trajet trouvé : un test, un print, un point d'arrêt ?
- Avez-vous été tenté de tester toutes les heures ? Qu'avez-vous décidé ?
- Quelle partie aurait été plus facile avec des noms ou des commentaires plus clairs ?

## Récap

### Ce que le faire à la main a montré

- Suivre les deux branches explique pourquoi `23:40` mène à la grange et `04:00` à Alberon.
- Le test ajouté garde la trace d'un détour vérifié, pour ne pas avoir à le retracer.

### À retenir

1. **Clean code et debugging vont ensemble.** Des noms et des commentaires trompeurs rendent le trajet plus difficile
   à suivre. Lisez ce que fait chaque relais et vérifiez quelle branche votre entrée emprunte.
2. **Des petits tests unitaires pour un retour rapide.** Ajoutez les vôtres pour vérifier ce que vous pensez avoir compris du code,  
   et gardez-les : la personne suivante pourra les lancer aussi.

> **Quand le code ne dit pas la vérité, laissez un test unitaire vous la dire.**
