#!/bin/bash

if [[ "$(docker images -q java-workshop 2> /dev/null)" == "" ]]; then
  echo "Building Docker image for the first time..."
  docker build -t java-workshop .
fi

TASK=${1:-1}
TASK_NUM=$(printf "%02d" "$TASK")
MAIN_CLASS="workshop.task${TASK_NUM}.Task${TASK_NUM}"

echo "--- Running Task $TASK_NUM ($MAIN_CLASS) inside Docker ---"

docker run --rm \
  -v "$(pwd)/src:/workspace/src" \
  java-workshop -PmainClass="$MAIN_CLASS"