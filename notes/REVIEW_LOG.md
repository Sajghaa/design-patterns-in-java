# Design Patterns Review Log

> Rule: one pattern per sitting. Run the code, don't just read it.
> Fill the 3-line card after each session.

## Legend
- ✅ Reviewed & ran code
- 📝 Cheat card written
- 🧪 Exercise done
- ⬜ Not started

---

## Creational

| Pattern | Status | Date | Cheat card | Exercise |
|---|---|---|---|---|
| Singleton | ⬜ | | | `Exercises/Exercise.md` |
| Factory Method | ⬜ | | | — |
| Abstract Factory | ⬜ | | | — |
| Builder | ⬜ | | | `exercises/Exercise.md` |
| Prototype | ⬜ | | | — |

## Structural

| Pattern | Status | Date | Cheat card | Exercise |
|---|---|---|---|---|
| Adapter | ⬜ | | | — |
| Bridge | ⬜ | | | — |
| Composite | ⬜ | | | — |
| Decorator | ⬜ | | | `src/Exercises/Exercises.md` |
| Facade | ⬜ | | | `exercises/Exercise.md` |
| Flyweight | ⬜ | | | — |
| Proxy | ⬜ | | | — |

## Behavioral

| Pattern | Status | Date | Cheat card | Exercise |
|---|---|---|---|---|
| Chain of Responsibility | ⬜ | | | — |
| Command | ⬜ | | | — |
| Iterator | ⬜ | | | — |
| Mediator | ⬜ | | | — |
| Memento | ⬜ | | | — |
| Observer | ⬜ | | | `exercises/Exercise.md` |
| State | ⬜ | | | — |
| Strategy | ⬜ | | | `exercises/Exercise.md` |
| Template Method | ⬜ | | | — |
| Visitor | ⬜ | | | — |

---

## Cheat cards

### Strategy
- **Problem:** Algorithm varies at runtime; `if/else` chains grow per variant.
- **Shape:** Context holds a `Strategy` interface; concrete strategies are swappable.
- **Trade-off:** Client must know strategies exist; overkill for 2 fixed branches.

### Observer
- **Problem:** One object changes; many others need to react without tight coupling.
- **Shape:** `Subject` keeps a list of `Observer`s; `notify()` on change.
- **Trade-off:** Notification order/error handling is tricky; memory leaks if observers aren't detached.

### Prototype
- **Problem:** Rebuilding near-identical objects at every call site duplicates field setup and drifts.
- **Shape:** Object exposes `copy()`; configure one template, clone it on demand.
- **Trade-off:** Deep vs shallow copy matters for mutable fields; overkill if construction is cheap.

<!-- append new cards below in the same 3-line format -->

### Template Method
- **Problem:** Same step order, differing details, copy-pasted across classes.
- **Shape:** Base class `final` skeleton calling abstract hooks; subclasses fill hooks.
- **Trade-off:** Inheritance couples subclass to base; use Strategy if you need runtime swap.