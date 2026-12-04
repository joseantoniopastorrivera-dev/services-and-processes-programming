#!/usr/bin/env bash
# Compile every IntelliJ project (each folder named src) and check that the
# UT2 exam's parallel C1 analysis prints the same secret code as the sequential one.
set -euo pipefail

failed=0
while IFS= read -r src; do
    out=$(mktemp -d)
    if find "$src" -name '*.java' -print0 | xargs -0 javac -nowarn -encoding UTF-8 -d "$out"; then
        echo "ok   $src"
    else
        echo "FAIL $src"
        failed=1
    fi
done < <(find . -type d -name src -not -path './.git/*' | sort)

# C1: the parallel secret code must match the sequential one.
project=ut2-hilos/examen/solucion
pkg=$(ls "$project/src")
out=$(mktemp -d)
find "$project/src" -name '*.java' -print0 | xargs -0 javac -nowarn -encoding UTF-8 -d "$out"
sequential=$(cd "$project" && java -cp "$out" "$pkg.c1.AnalisisSecuencial" | grep 'secreto')
parallel=$(cd "$project" && java -cp "$out" "$pkg.c1.AnalisisParalelo" | grep 'secreto')
echo "sequential: $sequential"
echo "parallel:   $parallel"
if [ "$sequential" != "$parallel" ]; then
    echo "FAIL C1 secret codes differ"
    failed=1
fi

exit "$failed"
