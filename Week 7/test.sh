#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd "$(dirname "$0")" && pwd)"
build_dir="$(mktemp -d)"
trap 'rm -r "$build_dir"' EXIT
mkdir "$build_dir/queue" "$build_dir/students"

javac -encoding UTF-8 -d "$build_dir/queue" "$project_dir"/LAB7_Exercise1/*.java
javac -encoding UTF-8 -d "$build_dir/students" "$project_dir"/LAB7_Exercise2/*.java

java -cp "$build_dir/queue" ReverseQueueDemo > "$build_dir/queue.txt"
diff -u - "$build_dir/queue.txt" <<'EXPECTED'
Original Queue:
10 -> 20 -> 30 -> 40 -> 50

Reversed Queue:
50 -> 40 -> 30 -> 20 -> 10
EXPECTED

java -cp "$build_dir/students" Main > "$build_dir/students.txt"
diff -u - "$build_dir/students.txt" <<'EXPECTED'

Waiting Queue:
24444001 - Ali - 0
24444002 - Ayse - 0
24444003 - Mehmet - 0
24444004 - Zeynep - 0
24444005 - Can - 0

--- Grading Assignments ---
Ali graded: 80
Ayse graded: 95
Mehmet graded: 65

Waiting Queue:
24444004 - Zeynep - 0
24444005 - Can - 0

--- Search Student ---
Student found: 24444004 - Zeynep - 0

--- Delete Student ---
Student 24444005 deleted successfully.

Student Records (Forward):
24444001 - Ali - 80
24444002 - Ayse - 95
24444003 - Mehmet - 65
24444004 - Zeynep - 0

--- Selection Sort Result ---

Student Records (Forward):
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95

--- Insertion Sort Result ---

Student Records (Forward):
24444004 - Zeynep - 0
24444003 - Mehmet - 65
24444001 - Ali - 80
24444002 - Ayse - 95
EXPECTED

echo "Both demos match the expected output."
