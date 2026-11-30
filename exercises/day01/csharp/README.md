# Gift Allocator (C#)

**Requirements:** .NET SDK 10 (`dotnet --version`).

Run from this folder:

```
dotnet test                                # the approval test
dotnet run --project src/GiftAllocation    # Program, the old delivery log
```

## Files

- `src/GiftAllocation/GiftAllocator.cs`: the legacy engine (`Allocate(string, int, bool)`).
- `src/GiftAllocation/Program.cs`: the delivery log.
- `tests/GiftAllocation.Tests/GiftAllocatorApprovalTests.cs`: the approval test (ApprovalTests + xUnit). The library
  is wired, the report is empty: what goes in it is up to you.

## Approving

The first `dotnet test` fails: there is no baseline yet. ApprovalTests writes, next to the test, in
`tests/GiftAllocation.Tests/`:

- `GiftAllocatorApprovalTests.AllocationMatchesApprovedBaseline.received.txt`: what your report shows today.

A diff tool may open to show it. Read the received file, check it against what you traced by hand, then approve it by
renaming it to `GiftAllocatorApprovalTests.AllocationMatchesApprovedBaseline.approved.txt` (or, once an approved file
exists, by replacing its content with the received one). Run `dotnet test` again: green. The received files are
ignored by git.

---

# Répartiteur de cadeaux (C#)

**Prérequis :** SDK .NET 10 (`dotnet --version`).

À lancer depuis ce dossier :

```
dotnet test                                # le test d'approbation
dotnet run --project src/GiftAllocation    # Program, l'ancien journal de livraison
```

## Fichiers

- `src/GiftAllocation/GiftAllocator.cs` : le moteur historique (`Allocate(string, int, bool)`).
- `src/GiftAllocation/Program.cs` : le journal de livraison.
- `tests/GiftAllocation.Tests/GiftAllocatorApprovalTests.cs` : le test d'approbation (ApprovalTests + xUnit). La
  bibliothèque est branchée, le rapport est vide : à toi de décider ce qu'il contient.

## Approuver

Le premier `dotnet test` échoue : il n'y a pas encore de référence. ApprovalTests écrit, à côté du test, dans
`tests/GiftAllocation.Tests/` :

- `GiftAllocatorApprovalTests.AllocationMatchesApprovedBaseline.received.txt` : ce que montre ton rapport aujourd'hui.

Un outil de diff peut s'ouvrir pour le montrer. Lis le fichier received, compare-le à ce que tu as calculé à la main,
puis approuve-le en le renommant en `GiftAllocatorApprovalTests.AllocationMatchesApprovedBaseline.approved.txt` (ou,
une fois qu'un fichier approuvé existe, en remplaçant son contenu par celui du received). Relance `dotnet test` :
vert. Les fichiers received sont ignorés par git.
