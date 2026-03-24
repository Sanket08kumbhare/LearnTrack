# Design Notes

## Why ArrayList Instead of Array?

Java arrays have a fixed size that must be declared at creation time (e.g., `new Student[50]`). This is a problem because we do not know in advance how many students or courses the system will hold.

`ArrayList` grows automatically as items are added. Internally it doubles its capacity when it runs out of space, so you never have to manage resizing manually. It also provides helpful methods like `add()`, `remove()`, `get()`, and `size()` that make the repository code much simpler than equivalent array code would be.

The one trade-off is a small memory overhead compared to a plain array, but for a learning project of this scale that is completely irrelevant.

---

## Where Static Members Are Used and Why

### `IdGenerator` (util/IdGenerator.java)

```
private static int studentCounter    = 0;
private static int courseCounter     = 0;
private static int enrollmentCounter = 0;
```

These counters are `static` because they belong to the *class*, not to any particular instance. There is only one counter for all students in the entire application — it would make no sense to have a separate counter per `IdGenerator` object. The methods are also `static` so callers can use them without creating an `IdGenerator` instance: `IdGenerator.getNextStudentId()`.

### `AppConstants` and `MenuOptions` (constants/)

All constants are `static final`. `static` means they live on the class (not on instances), and `final` means they cannot be changed after initialisation. This combination is the standard Java pattern for application-wide constants — they act like named magic numbers that are easy to find and update in one place.

### `InputValidator` (util/InputValidator.java)

All methods are `static` because the class holds no state — it is a collection of pure functions. Making them static means callers do not need to create an `InputValidator` object just to call `requireNonBlank()`.

---

## Where Inheritance Is Used and What Was Gained

### `Person → Student` and `Person → Trainer`

`Student` and `Trainer` both extend `Person`. This means they both automatically get the `id`, `firstName`, `lastName`, and `email` fields, as well as the `getDisplayName()` method, without duplicating code.

**What was gained:**

1. **No code duplication.** The four common fields are declared once in `Person`. Without inheritance, `Student` and `Trainer` would each need their own copies.

2. **Polymorphism.** A method or collection that accepts a `Person` reference can hold both `Student` and `Trainer` objects. This is the foundation for writing flexible, reusable code.

3. **Method overriding.** `Student` overrides `getDisplayName()` to append the batch name, and `Trainer` overrides it to prefix "Trainer". The same method call produces different output depending on the actual object type — this is runtime polymorphism.

4. **`super()` practice.** Each sub-class constructor calls `super(id, firstName, lastName, email)` to initialise the fields owned by `Person`, rather than duplicating that initialisation.

---

## Constructor Overloading Example

`StudentService` offers two `addStudent` methods:

```java
// Without email
addStudent(String firstName, String lastName, String batch)

// With email
addStudent(String firstName, String lastName, String email, String batch)
```

This lets the UI collect only the information the user provides. If the user leaves the email blank, the first overload is called and a `Student` object is created without an email. If they provide one, the second overload validates it first before creating the student. The two constructors on the `Student` entity class mirror this same pattern.

---

## Separation of Concerns

The project is deliberately split into four layers:

| Layer | Package | Responsibility |
|-------|---------|----------------|
| Entity | `entity/` | Pure data — fields, getters, setters, constructors |
| Repository | `repository/` | Store and retrieve objects from the in-memory ArrayList |
| Service | `service/` | Business rules, validation, orchestration |
| UI | `Main.java` | Display menus, read input, call services, print results |

`Main.java` never touches a repository directly, and services never print to the console. This makes each layer easy to understand, test, and change independently.
