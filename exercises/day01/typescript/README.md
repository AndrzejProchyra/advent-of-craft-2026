# Gift Allocator (TypeScript)

**Requirements:** Node.js 22.18+ (`node -v`), for the delivery log that runs TypeScript directly.

Run from this folder:

```
npm install
npm test        # the approval test (Jest + approvals)
npm run log     # src/main.ts, the old delivery log
```

## Files

- `src/giftAllocator.ts`: the legacy engine.
- `src/main.ts`: the delivery log.
- `test/giftAllocatorApproval.test.ts`: the approval test (approvals + Jest). The library is wired, the report is
  empty: what goes in it is up to you.

## Approving

The first `npm test` fails: there is no baseline yet. approvals writes two files next to the test, in `test/`:

- `giftAllocatorApproval.test.allocation_matches_approved_baseline.received.txt`: what your report shows today.
- `giftAllocatorApproval.test.allocation_matches_approved_baseline.approved.txt`: empty, nothing approved yet.

A diff tool may open, or the difference is printed in the console. Read the received file, check it against what you
traced by hand, then approve it by renaming it over the `.approved.txt` file (or copying its content into it). Run
`npm test` again: green. The received files are ignored by git.

---

# Répartiteur de cadeaux (TypeScript)

**Prérequis :** Node.js 22.18+ (`node -v`), pour le journal de livraison qui exécute le TypeScript directement.

À lancer depuis ce dossier :

```
npm install
npm test        # le test d'approbation (Jest + approvals)
npm run log     # src/main.ts, l'ancien journal de livraison
```

## Fichiers

- `src/giftAllocator.ts` : le moteur historique.
- `src/main.ts` : le journal de livraison.
- `test/giftAllocatorApproval.test.ts` : le test d'approbation (approvals + Jest). La bibliothèque est branchée, le
  rapport est vide : à vous de décider ce qu'il contient.

## Approuver

Le premier `npm test` échoue : il n'y a pas encore de référence. approvals écrit deux fichiers à côté du test, dans
`test/` :

- `giftAllocatorApproval.test.allocation_matches_approved_baseline.received.txt` : ce que montre votre rapport
  aujourd'hui.
- `giftAllocatorApproval.test.allocation_matches_approved_baseline.approved.txt` : vide, rien n'est encore approuvé.

Un outil de diff peut s'ouvrir, ou la différence s'affiche dans la console. Lisez le fichier received, comparez-le à
ce que vous avez calculé à la main, puis approuvez-le en le renommant par-dessus le fichier `.approved.txt` (ou en
copiant son contenu dedans). Relancez `npm test` : vert. Les fichiers received sont ignorés par git.
