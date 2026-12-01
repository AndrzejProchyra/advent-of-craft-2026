# Gift Allocator (Python)

**Requirements:** Python 3.12+ (`python --version`) and [uv](https://docs.astral.sh/uv/) (`uv --version`).

Run from this folder:

```
uv run pytest                            # the approval test (pytest + approvaltests)
uv run python -m gift_allocation.main    # the old delivery log
```

Without uv: `pip install pytest approvaltests`, then `python -m pytest` and `python -m gift_allocation.main`.

## Files

- `gift_allocation/gift_allocator.py`: the legacy engine (`GiftAllocator.allocate(child_name, age, nice)`, and the
  running total in `GiftAllocator.total_gifts()`).
- `gift_allocation/main.py`: the delivery log.
- `tests/test_gift_allocator_approval.py`: the approval test (approvaltests + pytest). The library is wired, the report
  is empty: what goes in it is up to you.

## Approving

The first `uv run pytest` fails: there is no baseline yet. approvaltests writes one file next to the test, in `tests/`:

- `test_gift_allocator_approval.test_allocation_matches_approved_baseline.received.txt`: what your report shows today.

There is no `.approved.txt` yet: nothing is approved. A diff tool may open, or the paths are printed in the console.
Read the received file, check it against what you traced by hand, then approve it by renaming it to
`test_gift_allocator_approval.test_allocation_matches_approved_baseline.approved.txt`. Run `uv run pytest` again:
green. The received files are ignored by git.

---

# Répartiteur de cadeaux (Python)

**Prérequis :** Python 3.12+ (`python --version`) et [uv](https://docs.astral.sh/uv/) (`uv --version`).

À lancer depuis ce dossier :

```
uv run pytest                            # le test d'approbation (pytest + approvaltests)
uv run python -m gift_allocation.main    # l'ancien journal de livraison
```

Sans uv : `pip install pytest approvaltests`, puis `python -m pytest` et `python -m gift_allocation.main`.

## Fichiers

- `gift_allocation/gift_allocator.py` : le moteur historique (`GiftAllocator.allocate(child_name, age, nice)`, et le
  total cumulé dans `GiftAllocator.total_gifts()`).
- `gift_allocation/main.py` : le journal de livraison.
- `tests/test_gift_allocator_approval.py` : le test d'approbation (approvaltests + pytest). La bibliothèque est
  branchée, le rapport est vide : à vous de décider ce qu'il contient.

## Approuver

Le premier `uv run pytest` échoue : il n'y a pas encore de référence. approvaltests écrit un fichier à côté du test,
dans `tests/` :

- `test_gift_allocator_approval.test_allocation_matches_approved_baseline.received.txt` : ce que montre votre rapport
  aujourd'hui.

Il n'y a pas encore de `.approved.txt` : rien n'est approuvé. Un outil de diff peut s'ouvrir, sinon les chemins
s'affichent dans la console. Lisez le fichier received, comparez-le à ce que vous avez calculé à la main, puis
approuvez-le en le renommant en `test_gift_allocator_approval.test_allocation_matches_approved_baseline.approved.txt`.
Relancez `uv run pytest` : vert. Les fichiers received sont ignorés par git.
