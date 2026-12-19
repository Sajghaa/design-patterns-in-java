# Prototype Pattern

## Problem
Creating many near-identical objects by hand means retyping all fields at
every call site. If the "default" changes, every call site must be updated.

## Solution
Give objects a method that copies themselves (`copy()`). Configure one
template once, then copy it whenever you need another instance.

## Files
- `src/WithoutPrototype.java` — the duplication problem
- `src/WithPrototype.java` — `Invoice.copy()` + demo

## When to use
- You need many copies of a pre-configured object
- Construction is expensive or verbose

## When NOT to use
- Construction is cheap → just `new` it
- Objects are immutable → share the same instance, no copy needed

## Note
`copy()` is named that way on purpose — not `clone()`. Java's built-in
`Object.clone()` is `protected` and comes with `Cloneable`/shallow-copy
quirks. A plain `copy()` method is clearer and avoids all of that.

## Related
- **Builder** — builds from scratch; Prototype copies an existing instance
- **Abstract Factory** — can be implemented by copying prototypes