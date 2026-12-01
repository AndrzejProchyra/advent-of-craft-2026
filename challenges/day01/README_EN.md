![Day 1: The Gift Allocator That Kept Breaking](img/card-en.webp)

# Day 1: The Gift Allocator That Kept Breaking

## The Scenario

You've inherited the **Gift Allocation Engine** at Xmas Town. It decides how many gifts each child gets on
delivery night: given a child's name, age, and whether they're on the nice list, it returns a number of gifts.

The code "works", and it has kept working for years. But for the last 6 months, the team asked an AI assistant to
"clean it up". Every time, the result *seemed better* but **broke Christmas in pre-production.** Six attempts. Six
rollbacks.

Alberon, the new CTO, doesn't trust it any more than you do. He pulled this report from last year's delivery data
(it's what the delivery log prints) and left it on your desk:

```
ALLOC|Carol|20|0|1
ALLOC|Alice|20|1|3
ALLOC|Bob|20|0|1
TOTAL|5
```

His sticky note: *"This is not a test. I want a proper test suite before anyone touches this code. _ A."*

**The actual requirement is simple:**
> Make the allocator readable for a new hire in under a minute, without changing a single gift count.

**WARNING:** Timmy is the mayor's kid and he gets double. Don't touch that double, unless you want to explain it to
the mayor on Christmas morning.

## Your Task (22 minutes)

**Read the code** → **Pin the behavior** → **Refactor** → **Verify**

- The approval test is wired and its report is empty: what goes in it is up to you.
- Keep the allocation method's signature.
- **The trap:** the report works in production despite the state of the code and its comments. How can you be sure
  your refactor didn't break anything?

## Hints (if stuck)

<details><summary>Hint 1</summary>

A green test with an empty report proves nothing. Neither does one with three kids.
</details>

<details><summary>Hint 2</summary>

Coverage can help: run your test with it and look at what your cases never reach.
</details>

## How to play

1. **Open the code without your agent.**
2. **Do the challenge** in 22 minutes.
3. **Post on [Discord](https://discord.gg/qEVTkqD4E)** how you did it and what you take away from it.
4. **Compare** your solution with the other crafters'.

## Getting started

[Java](../../exercises/day01/java/README.md) · [C#](../../exercises/day01/csharp/README.md) · [Kotlin](../../exercises/day01/kotlin/README.md) · [TypeScript](../../exercises/day01/typescript/README.md) · [Python](../../exercises/day01/python/README.md) · [Rust](../../exercises/day01/rust/README.md) · [Scala](../../exercises/day01/scala/README.md)
