#!/bin/bash
# Usage: ./run.sh task01

TASK=$1

if [ -z "$TASK" ]; then
  echo "Error: Please specify a task package (e.g. ./run.sh task01)"
  exit 1
fi

docker run --rm \
  -v "$(pwd)":/workspace \
  -v maven-repo:/root/.m2 \
  java-workshop \
  mvn test -Dtest="com.workshop.${TASK}.**"