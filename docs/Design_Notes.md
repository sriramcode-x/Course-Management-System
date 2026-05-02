# Design Notes

## 1. Why ArrayList instead of plain arrays?

Arrays in Java have a **fixed size** decided at creation time. For a student management system, you never know upfront how many students will be added, so sizing an array is either wasteful or limiting.

`ArrayList` solves this because it **grows dynamically** as elements are added. It also provides built-in methods like `add()`, `remove()`, and `size()` that make the code much more readable than manually shifting elements in a plain array.

The one trade-off is a small memory overhead, but for the scale of this project that is completely irrelevant.

---

## 2. Where static members are used and why

Static members are used in `IdGenerator` (the `studentCounter`, `courseCounter`, etc. fields and the `getNextStudentId()` family of methods).

The reason is straightforward: an ID counter must be **shared across every object** of a given type, not owned by any single instance. If the counter were an instance variable, each `StudentService` object would have its own counter starting from zero, producing duplicate IDs. Making it `static` means there is exactly one counter for the entire JVM lifetime — which is precisely what we need.

The `IdGenerator` class itself has a private constructor to prevent instantiation; it is intentionally a pure utility class.

---

## 3. Where inheritance is used and what was gained

`Student` and `Trainer` both extend `Person`.

**What was gained:**

- **Code reuse** — `id`, `firstName`, `lastName`, and `email` fields plus their getters/setters are defined once in `Person` and inherited for free by both subclasses. Without inheritance, those four fields would have to be copy-pasted into every class.

- **Polymorphism** — Both subclasses override `getDisplayName()`. Code that holds a `Person` reference can call `getDisplayName()` without knowing whether it is actually a `Student` or a `Trainer` — the correct version runs automatically.

- **Extensibility** — If an `Admin` role were added later, it would simply extend `Person` and inherit all common behaviour immediately.

---

## 4. Separation of concerns

| Layer | Package | Responsibility |
|-------|---------|----------------|
| Entity | `entity` | Data — fields, constructors, getters/setters, `toString` |
| Service | `service` | Business logic — validation, CRUD, cross-entity rules |
| UI | `ui` | User interaction — menus, reading input, printing output |
| Exception | `exception` | Custom exception types |
| Util | `util` | Stateless helpers — ID generation, input validation |

`Main.java` never contains business logic; it only reads input and delegates to service methods. This makes the services independently testable and keeps the UI thin.
