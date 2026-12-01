#!/usr/bin/env bash
set -e

# Executa o Fliperama a partir desta pasta e remove os .class ao terminar.
cd "$(dirname "$0")"

limpar_classes() {
    rm -f -- *.class
}

trap limpar_classes EXIT

javac -Xlint:all *.java
java Fliperama
