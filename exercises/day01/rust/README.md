# Gift Allocator (Rust)

**Requirements:** Rust 1.85+ (edition 2024) with cargo (`cargo --version`), via [rustup](https://rustup.rs). On
Windows, the default MSVC toolchain needs the Visual Studio Build Tools (C++); without them, use
`rustup default stable-x86_64-pc-windows-gnu` with a GCC such as [WinLibs](https://winlibs.com).

Run from this folder:

```
cargo test    # the approval test (insta)
cargo run     # src/main.rs, the old delivery log
```

## Files

- `src/gift_allocator.rs`: the legacy engine (`GiftAllocator::allocate(&self, child_name, age, nice)`, and the
  running total in `GiftAllocator::total_gifts()`).
- `src/main.rs`: the delivery log.
- `tests/gift_allocator_approval.rs`: the approval test. Rust's approval library is
  [insta](https://insta.rs), which calls the approved file a *snapshot*. The library is wired, the report is empty:
  what goes in it is up to you.

## Approving

The first `cargo test` fails: there is no baseline yet. insta prints the difference in the console and writes one
file in `tests/snapshots/`:

- `gift_allocator_approval__allocation_matches_approved_baseline.snap.new`: what your report shows today, under a
  short header between two `---` lines.

There is no `.snap` yet: nothing is approved. Read the `.snap.new` file, check it against what you traced by hand,
then approve it by renaming it to `gift_allocator_approval__allocation_matches_approved_baseline.snap` (or, with
[cargo-insta](https://insta.rs/docs/cli/) installed, `cargo insta review`). Run `cargo test` again: green. The
`.snap.new` files are ignored by git.

---

# Répartiteur de cadeaux (Rust)

**Prérequis :** Rust 1.85+ (édition 2024) avec cargo (`cargo --version`), via [rustup](https://rustup.rs). Sous
Windows, la chaîne MSVC par défaut demande les Visual Studio Build Tools (C++) ; sans eux, utilisez
`rustup default stable-x86_64-pc-windows-gnu` avec un GCC comme [WinLibs](https://winlibs.com).

À lancer depuis ce dossier :

```
cargo test    # le test d'approbation (insta)
cargo run     # src/main.rs, l'ancien journal de livraison
```

## Fichiers

- `src/gift_allocator.rs` : le moteur historique (`GiftAllocator::allocate(&self, child_name, age, nice)`, et le
  total cumulé dans `GiftAllocator::total_gifts()`).
- `src/main.rs` : le journal de livraison.
- `tests/gift_allocator_approval.rs` : le test d'approbation. En Rust, la bibliothèque d'approbation est
  [insta](https://insta.rs), qui appelle le fichier approuvé un *snapshot*. La bibliothèque est branchée, le rapport
  est vide : à vous de décider ce qu'il contient.

## Approuver

Le premier `cargo test` échoue : il n'y a pas encore de référence. insta affiche la différence dans la console et
écrit un fichier dans `tests/snapshots/` :

- `gift_allocator_approval__allocation_matches_approved_baseline.snap.new` : ce que montre votre rapport
  aujourd'hui, sous un court en-tête entre deux lignes `---`.

Il n'y a pas encore de `.snap` : rien n'est approuvé. Lisez le fichier `.snap.new`, comparez-le à ce que vous avez
calculé à la main, puis approuvez-le en le renommant en
`gift_allocator_approval__allocation_matches_approved_baseline.snap` (ou, avec
[cargo-insta](https://insta.rs/docs/cli/) installé, `cargo insta review`). Relancez `cargo test` : vert. Les
fichiers `.snap.new` sont ignorés par git.
