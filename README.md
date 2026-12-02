# Advent of Code

Solutions to [Advent of Code](https://adventofcode.com) puzzles in Java, one folder per day.

## Layout

| Path | What it is |
|---|---|
| `template/` | `Main.java`, the starting point for each day. It reads the puzzle input and has helpers for lines, numbers, grids and blank-line sections. |
| `day01/`, `day02/`, ... | One folder per day. The solution is that day's `Main.java`, in package `day01`, `day02`, ..., so every day can have its own `Main` in one IntelliJ project. |
| `newday.sh` | Creates the next day's folder from the template. |

## Each day

Run these from this folder (`AdventOfCode`).

1. Start the day:

   ```bash
   sh newday.sh 3
   ```

   This creates `day03/` with `Main.java` (already set to `package day03;`) and empty `input1.txt` and `input2.txt` files.
2. Paste your puzzle inputs into `day03/input1.txt` and `day03/input2.txt`, then write `part1` and `part2` in `day03/Main.java`.
3. Run it:
   - **IntelliJ:** click the run arrow next to `main`. It reads `day03/input1.txt`. To use another file, add its path (for example `day03/input2.txt`) under Run > Edit Configurations > Program arguments.
   - **Terminal:**

     ```bash
     java day03/Main.java day03/input1.txt
     java day03/Main.java day03/input2.txt
     ```

4. When the day is solved, commit it:

   ```bash
   git add day03
   git commit -m "Day 3"
   ```

`git log --oneline` then lists the days you have committed.

The program reads its input from a file, so it needs the file on disk. Run it from this folder (`AdventOfCode`) so the `day03/input1.txt` path resolves.

## Puzzle inputs

Puzzle inputs stay out of git (see `.gitignore`), because Advent of Code asks people not to publish them.
