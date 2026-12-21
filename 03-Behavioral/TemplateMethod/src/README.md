# Template Method Pattern

## Problem
Several classes run the same sequence of steps with only a few steps
differing. Copy-pasting the sequence duplicates the order and the shared
steps, and lets the variants drift apart.

## Solution
Put the fixed sequence in a base class as a `final` **template method**
that calls overridable **hook** steps. Subclasses implement only the hooks.

## Files
- `src/WithoutTemplateMethod.java` — duplicated routine in Coffee/Tea
- `src/WithTemplateMethod.java` — `Beverage.prepare()` + hooks

## When to use
- Same algorithm steps, differing details
- You want to enforce the order and reuse the shared steps

## When NOT to use
- Steps genuinely differ in order per variant (use Strategy instead)
- You don't want inheritance coupling (composition = Strategy)

## Note
`prepare()` is `final` on purpose — subclasses override steps, never the
algorithm. Breaking that rule kills the pattern.

## Related
- **Strategy** — composition-based alternative: swap the whole algorithm
  at runtime instead of inheriting a fixed skeleton
- **Factory Method** — often a hook inside a template method