@echo off
echo Компиляция проекта...
mkdir bin 2>nul
javac -d bin src/*.java
if %errorlevel% == 0 (
    echo Компиляция успешно завершена!
) else (
    echo Ошибка компиляции!
    pause
    exit /b 1
)