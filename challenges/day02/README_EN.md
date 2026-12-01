![Day 02: Three departments, one train](img/card-en.webp)

# Day 02: Three departments, one train

## The Scenario

Alberon, the new CTO, wants to modernize the logistics of Xmas Town. Before any new system, he needs a real
**domain model**, and nobody in the town has ever written one. Every department just fills in its own form.

He gives you three documents, all about the same child's wooden train, from three departments: the Letter Office,
Workshop 3 and Dispatch. They follow the train through the town, in order: the Letter Office reads the letter,
Workshop 3 makes the train, Dispatch delivers it.

The departments use the same words for different things and different words for the same thing. Alberon will not
accept a model that copies the forms. He wants one the whole town can speak.

**The actual requirement is simple:**
> Model what the three documents are about, and give every concept one name that means one thing.

## Your Task (30 minutes)

**Read the forms** → **Model and record your decisions**

- There is no code yet: an empty project per stack, and the three documents in `documents/`.
- Your model is plain data: classes with no behaviour and no tests.
- Next to it goes a `GLOSSARY.md`: for each term, what it means, what it is not, and which department words it
  replaces.
- Every name is yours to decide.
- **The trap:** each document reads fine on its own, and the words only collide once the three share one model. When
  two names collide, what is the business really talking about?

## Hints (if stuck)

<details><summary>Hint 1</summary>

Pick a word that appears in two documents. Does it point to the same thing both times?
</details>

<details><summary>Hint 2: Alberon's questions</summary>

Your model and your glossary should answer these without "it depends on the department":
- A clerk types `88231`. What do they get?
- How many trains did Workshop 3 build, and for how many children?
- What is the status of Mia's wish?
</details>

## How to play

1. **Open the code with or without your agent:** Alberon isn't fond of AI: you decide what each term means. If you use
   an agent, give it your definition and ask which words still have two meanings.
2. **Do the challenge** in 30 minutes.
3. **Post on [Discord](https://discord.gg/qEVTkqD4E)** the word that gave you the hardest time, what you decided it
   means, and what you take away from it.
4. **Compare** your glossary with the other crafters'.

## Getting started

[Java](../../exercises/day02/java/README.md) · [C#](../../exercises/day02/csharp/README.md) · [Kotlin](../../exercises/day02/kotlin/README.md) ·
[TypeScript](../../exercises/day02/typescript/README.md) · [Python](../../exercises/day02/python/README.md) · [Rust](../../exercises/day02/rust/README.md) ·
[Scala](../../exercises/day02/scala/README.md)
