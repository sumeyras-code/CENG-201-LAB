#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd "$(dirname "$0")" && pwd)"

javac "$project_dir"/Exercise1/*.java
javac "$project_dir"/Exercise2/*.java
javac "$project_dir"/Exercise3/*.java

exercise1_output="$(java -cp "$project_dir/Exercise1" QueueUsingArrayDemo)"
grep -Fq "Final Queue Size: 7" <<< "$exercise1_output"

exercise2_output="$(java -cp "$project_dir/Exercise2" BankDemo)"
grep -Fq "Waiting Queue: Zeynep -> Can" <<< "$exercise2_output"
grep -Fq "Teller 1: Can" <<< "$exercise2_output"

palindrome_output="$(printf 'RADAR\n' | java -cp "$project_dir/Exercise3" PalindromeDemo)"
grep -Fq '"RADAR" is a palindrome.' <<< "$palindrome_output"

non_palindrome_output="$(printf 'HELLO\n' | java -cp "$project_dir/Exercise3" PalindromeDemo)"
grep -Fq '"HELLO" is not a palindrome.' <<< "$non_palindrome_output"

find "$project_dir" -name '*.class' -delete
echo "All tests passed."
