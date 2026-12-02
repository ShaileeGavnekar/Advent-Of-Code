#!/bin/sh
# Starts a new day from the template.   Usage: sh newday.sh 3   (creates day03/)
# day03/Main.java gets "package day03;", and empty input1.txt and input2.txt are
# created for you to paste your puzzle inputs into.

case "$1" in
  ''|*[!0-9]*) echo "usage: sh newday.sh DAY   (for example: sh newday.sh 3)"; exit 1 ;;
esac
day=day$(printf '%02d' "$(expr "$1" + 0)")

cd "$(dirname "$0")" || exit 1
if [ -e "$day" ]; then
  echo "$day already exists"
  exit 1
fi

mkdir "$day" &&
  sed "s/^package template;/package $day;/" template/Main.java > "$day/Main.java" &&
  touch "$day/input1.txt" "$day/input2.txt" &&
  echo "created $day: write your code in $day/Main.java, paste your inputs into $day/input1.txt and $day/input2.txt"
