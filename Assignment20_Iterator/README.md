# Assignment 20 — Fibonacci sequence generator (Iterator pattern)

A console program that walks through the Fibonacci sequence 1, 1, 2, 3, 5, 8,
13, … with an iterator. The numbers are not stored in any collection: they are
computed on demand, one at a time, as the client asks for them. This is the
**Iterator** design pattern applied to a computed sequence instead of a stored
collection.

## The pattern in this project

| Role (GoF / course slides) | Class | Responsibility |
|----------------------------|-------|----------------|
| **Aggregate** (here *Sequence*) | `Sequence` | Interface that declares `iterator()`, returning an `Iterator<Integer>`. It extends `Iterable<Integer>`, so a sequence also works in a for-each loop. |
| **Concrete Aggregate** | `FibonacciSequence` | Knows the rule of the sequence: the first two numbers and `nextNumber(previous, current)`, which generates the next number when the iterator asks for it. Stores no numbers and no position. |
| **Iterator** | `java.util.Iterator<Integer>` | Java's ready-made iterator interface: `hasNext()` and `next()`. |
| **Concrete Iterator** | `FibonacciIterator` | Keeps the state of the calculation (the next two numbers) and moves one step forward on every `next()`. |
| **Client** | `Main` | Gets iterators from the sequence and decides when to stop. |

## Design decision: where the state is kept

The assignment asks where to keep the state of the calculation. It is kept in
**`FibonacciIterator`**, not in `FibonacciSequence`. The reasons are documented
in the code comments of both classes:

- **Independent iterators.** Each call to `iterator()` creates a new iterator
  with its own two numbers, starting from the beginning. Iterators over the
  same sequence never affect each other.
- **No shared position.** If the sequence kept the state, all its iterators
  would share one position: advancing one would make the others skip numbers,
  and a new iterator could not start from 1.
- **A stateless, shareable sequence.** `FibonacciSequence` only describes the
  rule (how the sequence starts and how the next number is computed), so one
  object can serve any number of iterators.

The division of work: **the sequence knows *how* the numbers are made, the
iterator knows *where* it is.**

## Stop conditions

The Fibonacci sequence is endless, and so is `FibonacciSequence`. The client
chooses where to stop, for example after 10 numbers or below a maximum value.

The only built-in limit is the element type, `Integer`: the 47th Fibonacci
number, 2,971,215,073, is larger than `Integer.MAX_VALUE` (2,147,483,647).
The iterator computes with `long` internally, so it can see that the next number
would not fit, and `hasNext()` returns `false` after the 46th number instead of
returning a wrong, overflowed value. Calling `next()` after that throws
`NoSuchElementException`, as the `Iterator` contract requires.

## Output

`Main` shows the first 10 numbers (the assignment's demo), two independent
iterators, a for-each loop with a client stop condition, and the int limit:

```
=== 1) The first 10 Fibonacci numbers ===
Fibonacci #1: 1
Fibonacci #2: 1
Fibonacci #3: 2
Fibonacci #4: 3
Fibonacci #5: 5
Fibonacci #6: 8
Fibonacci #7: 13
Fibonacci #8: 21
Fibonacci #9: 34
Fibonacci #10: 55

=== 2) Two independent iterators over the same sequence ===
Iterator A, 5 numbers: 1 1 2 3 5
Iterator B, 3 numbers: 1 1 2
Iterator A, 2 more:    8 13
Iterator B, 2 more:    3 5

=== 3) Fibonacci numbers below 1000 (for-each loop) ===
1 1 2 3 5 8 13 21 34 55 89 144 233 377 610 987

=== 4) No stop condition: iterate as far as an int allows ===
hasNext() became false after 46 numbers.
The largest Fibonacci number that fits in an int is #46: 1836311903
```

Section 2 shows the design decision at work: iterator B starts from 1 and
continues from its own position, regardless of how far iterator A has gone.

## How to compile and run

```bash
javac *.java
java Main
```

## Files

- `Sequence.java` — the aggregate interface (`iterator()`).
- `FibonacciSequence.java` — the Fibonacci rule; creates iterators.
- `FibonacciIterator.java` — the iterator; holds the state of the calculation.
- `Main.java` — the client and the demonstrations.
