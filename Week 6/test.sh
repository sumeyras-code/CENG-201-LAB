#!/usr/bin/env bash
set -euo pipefail

project_dir="$(cd "$(dirname "$0")" && pwd)"

javac "$project_dir"/LAB6_Exercise1/*.java
javac "$project_dir"/Exercise2/*.java

browser_output="$(java -cp "$project_dir/LAB6_Exercise1" BrowserDemo)"
grep -Fq "Current page: stackoverflow.com" <<< "$browser_output"
grep -Fq "Back stack (top -> bottom): Facebook.com -> google.com" <<< "$browser_output"
grep -Fq "Forward stack (top -> bottom): Empty" <<< "$browser_output"

reverse_output="$(java -cp "$project_dir/Exercise2" ReverseArray)"
grep -Fq "10 20 30 40 50" <<< "$reverse_output"
grep -Fq "50 40 30 20 10" <<< "$reverse_output"

find "$project_dir" -name '*.class' -delete
echo "All tests passed."
