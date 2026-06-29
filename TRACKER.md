# 📊 Java Learning Tracker

> **Started:** June 26, 2026
> **Goal:** Master Core Java + Java 8+ features for interviews
> **Current Focus:** 🔴 Multithreading & Concurrency

---

## 🟢 Completed Topics

### 1. Variables & Data Types ✅
**File:** `core-java/01-basics/Variables.java`
**Date:** June 26–28, 2026

- [x] 8 primitive data types (byte, short, int, long, float, double, char, boolean)
- [x] Type casting (widening & narrowing)
- [x] Reference types (String, Arrays)
- [x] `var` type inference (Java 10+)
- [x] Constants (`final`)
- [x] **Float/Double precision issues** — why 0.1 + 0.2 ≠ 0.3
- [x] **BigDecimal** — exact arithmetic for money
- [x] **Wrapper classes** (Integer, Double, Character, etc.)
- [x] Autoboxing & Unboxing
- [x] Integer Caching (-128 to 127)
- [x] `==` vs `.equals()` for wrappers
- [x] `parseInt()` vs `valueOf()`
- [x] Performance trap — wrappers in loops
- [x] When to use primitive vs wrapper
- [x] Character utility methods

**Key interview takeaways:**
- `new BigDecimal("0.1")` ✅ not `new BigDecimal(0.1)` ❌
- Use `compareTo()` for BigDecimal, not `equals()`
- Unboxing `null` → NullPointerException!
- Integer cache: `==` works for -128 to 127, fails beyond

---

### 2. Operators ✅
**File:** `core-java/01-basics/Operators.java`
**Date:** June 26–28, 2026

- [x] Arithmetic operators
- [x] Relational operators
- [x] Logical operators & short-circuit evaluation
- [x] Unary operators (pre/post increment)
- [x] Assignment operators
- [x] Ternary operator
- [x] **Integer division trap** — `10/3 = 3` not 3.33
- [x] **Division by zero** — int crashes, double gives Infinity
- [x] **Type promotion** — byte + byte = int (JVM has no byte arithmetic)
- [x] **Integer overflow** — silent wrap-around, `Math.addExact()` for safety
- [x] **String concatenation traps** — `1+2+"3" = "33"` vs `"1"+2+3 = "123"`
- [x] **`==` vs `.equals()`** — references vs content, String Pool
- [x] **String Pool & `intern()`**
- [x] **Integer Caching** — 127 == 127 is true, 128 == 128 is false
- [x] **Bitwise operators** — AND, OR, XOR, NOT
- [x] **Negative numbers in binary** — Two's Complement
- [x] **Shift operators** — `<<`, `>>`, `>>>`
- [x] XOR swap, even/odd check with `& 1`
- [x] `instanceof` and pattern matching (Java 16+)
- [x] Operator precedence traps

**Key interview takeaways:**
- Short-circuit: `false && (++x)` — x is never incremented
- `"Result: " + 10 + 20` = `"Result: 1020"` not 30!
- XOR swap: `a^=b; b^=a; a^=b;`
- `~n = -(n+1)`

---

### 3. Control Flow ✅
**File:** `core-java/02-control-flow/ControlFlow.java`
**Date:** June 26, 2026

- [x] if / else if / else
- [x] switch (traditional)
- [x] Switch expressions (Java 14+) with `yield`
- [x] for loop, enhanced for-each
- [x] while & do-while
- [x] break, continue
- [x] Labeled loops (`break outer`)

---

### 4. Collections Framework ✅
**File:** `core-java/05-collections/CollectionsBasics.java`
**Date:** June 28, 2026

- [x] **List Interface** — `ArrayList` vs `LinkedList` & sizing rules
- [x] **Set Interface** — `HashSet` vs `LinkedHashSet` vs `TreeSet`
- [x] **Map Interface** — `HashMap`, `LinkedHashMap`, `TreeMap`
- [x] **Queue & Deque** — `PriorityQueue` (Min-Heap) vs `ArrayDeque`
- [x] **Iterators** — Fail-Fast vs Fail-Safe (`CopyOnWriteArrayList`)
- [x] **Sorting** — `Comparable` vs `Comparator`
- [x] **Collections Utility Methods** — `sort()`, `reverse()`, `frequency()`, `max()`
- [x] **Immutable Collections** — `List.of()` (Java 9+)
- [x] **HashMap Internal Working** — Hashing, Collisions, Treeification (Java 8+)
- [x] **`hashCode()` & `equals()` Contract**

**Key interview takeaways:**
- HashMap transforms LinkedList to Red-Black Tree when bucket size > 8 & capacity >= 64.
- Fail-fast throws `ConcurrentModificationException`; use `Iterator.remove()` to edit safely during iteration.
- `Comparable` is natural order (`compareTo`), `Comparator` is custom external order (`compare`).

---

## 🟡 Paused Topics

### Generics & Wildcards ⏸️
**Status:** Understood basics, paused for later
**Paused on:** June 28, 2026
**Resume after:** Multithreading

**What I know so far:**
- [x] Why generics exist (type safety, no manual casting)
- [x] Using generics — `List<String>`, `Map<String, Integer>`
- [x] Creating generic class — `class Box<T>`
- [x] Generic methods — `<T> void print(T item)`

**Still need to learn:**
- [ ] Bounded generics — `<T extends Number>`
- [ ] Wildcards — `?`, `? extends T`, `? super T`
- [ ] PECS rule (Producer Extends, Consumer Super)
- [ ] Type erasure — what happens at runtime
- [ ] Generic interfaces
- [ ] Practice problems

---

## 🔴 Currently Learning

### Multithreading & Concurrency 🔄
**File:** `core-java/08-multithreading/MultithreadingBasics.java`
**Started:** June 28, 2026

- [ ] Creating threads — `Thread` vs `Runnable`
- [ ] `Runnable` vs `Callable` (return value, exceptions)
- [ ] Thread lifecycle (NEW → RUNNABLE → RUNNING → TERMINATED)
- [ ] `start()` vs `run()` — why calling `run()` directly is wrong
- [ ] `join()` — waiting for a thread to finish
- [ ] `synchronized` keyword
- [ ] `volatile` keyword
- [ ] Deadlock, race conditions
- [ ] `ExecutorService` & thread pools
- [ ] `CompletableFuture` (Java 8+)
- [ ] `ThreadLocal`
- [ ] `ConcurrentHashMap` vs `Hashtable` vs `SynchronizedMap`

---

## ⬜ Not Started Yet

### Core Java — Remaining
| Topic | File | Status |
|-------|------|--------|
| Arrays & Strings | `core-java/04-arrays-strings/` | ⬜ Not started |
| Collections Framework | `core-java/05-collections/` | ✅ Completed |
| Exception Handling | `core-java/06-exceptions/` | ⬜ Not started |
| File I/O | `core-java/07-file-io/` | ⬜ Not started |
| Design Patterns | `core-java/09-design-patterns/` | ⬜ Not started |
| DSA Basics | `core-java/10-dsa/` | ⬜ Not started |

### Java 8+ Features
| Topic | Status |
|-------|--------|
| Lambda Expressions & Functional Interfaces | ⬜ |
| Stream API (map, filter, reduce, collect) | ⬜ |
| Optional Class | ⬜ |
| Method References | ⬜ |
| Default & Static Methods in Interfaces | ⬜ |
| New Date/Time API (java.time) | ⬜ |

### Java 10–17+ Features
| Topic | Status |
|-------|--------|
| `var` — Local Variable Type Inference | ✅ (covered in Variables.java) |
| Records (Java 16) | ⬜ |
| Sealed Classes (Java 17) | ⬜ |
| Pattern Matching for instanceof (Java 16) | ✅ (covered in Operators.java) |
| Text Blocks (Java 15) | ⬜ |
| Switch Expressions (Java 14) | ✅ (covered in ControlFlow.java) |

### Interview-Critical Concepts
| Topic | Status |
|-------|--------|
| Mutable vs Immutable Classes | ⬜ |
| String Immutability & String Pool | ✅ (covered in Operators.java) |
| `==` vs `.equals()` vs `hashCode()` | ✅ (covered in Operators.java) |
| Comparable vs Comparator | ✅ (covered in CollectionsBasics.java) |
| Serialization & Deserialization | ⬜ |
| Shallow Copy vs Deep Copy | ⬜ |
| Generics & Wildcards | ⏸️ Paused |
| Enums (advanced usage) | ⬜ |
| Inner Classes | ⬜ |
| JVM Internals (Stack vs Heap, GC) | ⬜ |
| SOLID Principles | ⬜ |
| fail-fast vs fail-safe Iterators | ✅ (covered in CollectionsBasics.java) |
| HashMap Internals | ✅ (covered in CollectionsBasics.java) |

---

## 📝 Quick Notes & Doubts

| Date | Topic | Note |
|------|-------|------|
| Jun 27 | Byte | `byte + byte = int` because JVM has no byte arithmetic (no `badd` instruction) |
| Jun 27 | XOR | `a ^ a = 0`, `a ^ 0 = a` — used for finding single non-duplicate |
| Jun 27 | Two's Complement | Flip all bits + add 1 to get negative. `~n = -(n+1)` |
| Jun 28 | Float precision | `0.1 + 0.2 ≠ 0.3` — use BigDecimal for money |
| Jun 28 | BigDecimal | Use `new BigDecimal("0.1")` not `new BigDecimal(0.1)` |
| Jun 28 | Stack vs Heap | Primitives on Stack (fast, 4 bytes), Wrappers on Heap (slow, ~20 bytes) |
| Jun 28 | Generics | Paused — understood basics, will revisit `? extends` and `? super` later |
| Jun 28 | Collections | HashMap converts bucket LinkedList to Red-Black Tree at 8 items. Fail-fast throws `ConcurrentModificationException`. |

---

## 🎯 Weekly Goals

### Week 1 (Jun 26 – Jul 2)
- [x] Setup repo & GitHub
- [x] Variables, Data Types, Wrapper Classes
- [x] Operators (all tricky interview concepts)
- [x] Control Flow
- [ ] **Multithreading basics**
- [ ] **Start Collections or Exceptions**

### Week 2 (Jul 3 – Jul 9)
- [ ] Complete Multithreading
- [ ] Collections Framework
- [ ] Exception Handling
- [ ] Come back to Generics

### Week 3 (Jul 10 – Jul 16)
- [ ] Java 8 features (Lambda, Streams, Optional)
- [ ] Design Patterns
- [ ] Interview-critical concepts

---

*Last updated: June 28, 2026*
