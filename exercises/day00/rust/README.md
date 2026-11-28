# Town Wiring (Rust)

**Requires / Nécessite:** Rust 1.85+ (edition 2024) with cargo, via [rustup](https://rustup.rs). On Windows / Sous Windows : the default MSVC toolchain needs the Visual Studio Build Tools (C++); without them, use / sans eux, utilisez `rustup default stable-x86_64-pc-windows-gnu` with a GCC such as / avec un GCC comme [WinLibs](https://winlibs.com).

```bash
cargo test
```

Tests / Tests : `tests/find_the_control_center.rs`. The wiring starts in / Le câblage commence dans : `src/town.rs`. A failure shows `left` (what the town sent back) and `right` (what the test expects) / Un échec affiche `left` (ce que la ville a renvoyé) et `right` (ce que le test attend).
