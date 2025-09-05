#!/bin/bash
echo "Компиляция проекта..."
mkdir -p bin
javac -d bin src/*.java
if [ $? -eq 0 ]; then
    echo "Компиляция успешно завершена!"
else
    echo "Ошибка компиляции!"
    exit 1
fi