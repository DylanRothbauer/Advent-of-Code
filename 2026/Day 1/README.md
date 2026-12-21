# 🎄 Advent of Code — Day 1: Dusty Shed  
*Saving Christmas, One Supply Crate at a Time*

This contains my work for **Advent of Code 2026 – Day 1**, where the Elves need help identifying supplies in an old shed before a Christmas train can depart.  
The challenge revolves around **counting how frequently container IDs appear** and multiplying the three most or least common IDs.

---

## 🧩 Problem Summary

Bad weather has grounded the North Pole's planes, so the Elves are preparing an old train to collect supplies. Unfortunately, their inventory records are missing, and they no longer know which ID belongs to which type of supply.

You're given:

- A list of **container ID numbers**, one per line
- Multiple containers that may share the same ID
- A need to identify IDs based on **how often they appear**

For example:

```plaintext
57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
```

Both parts use the same list, but they look at opposite ends of the frequency ranking.

---

## ⭐ Part One — Three Most Common IDs

The Elves believe the **contraptions, gizmos, and apparatuses** are stored in the most common containers.

To find their IDs:

1. Count the occurrences of each unique container ID.
2. Identify the **three most frequent IDs**.
3. Multiply those three ID numbers together.

### Example Behavior

For the sample input, the three most common IDs are `76`, `57`, and `43`.

```plaintext
76 × 57 × 43 = 186276
```

**My puzzle answer:** `60660620` ✅

### My Approach

My Java implementation reads the input file, uses a `HashMap<Integer, Integer>` to count occurrences, and sorts the entries in descending order by frequency. It selects the first three IDs and multiplies them together.

---

## ⭐ Part Two — Three Least Common IDs

With the first supplies located, the Elves still need **thingamabobs, thingamajigs, and screws**. These supplies are believed to have the *fewest* containers.

This time:

1. Count the occurrences of each unique container ID.
2. Identify the **three least frequent IDs**.
3. Multiply those three ID numbers together.

### Example Behavior

For the same sample input, the three least common IDs are `45`, `78`, and `55`.

```plaintext
45 × 78 × 55 = 193050
```

**My puzzle answer:** `506810304` ✅

> **Implementation note:** My current `Main.java` implements the most-frequent-ID calculation for Part One. The Part Two answer above is my completed puzzle result; the least-frequent-ID logic is not yet included in that file.

---

## 📂 Project Structure

```plaintext
2026/
└── Day 1/
    ├── Main.java        # Java implementation (Part One)
    ├── input.txt        # Puzzle input
    └── README.md        # You're reading it!
```

---

## 🔗 Puzzle Link

[Advent of Code 2026 — Day 1: Dusty Shed](https://adventofcode.com/2026/day/1)

**Puzzle completed: ⭐⭐ (2 stars)**
