@echo off
if "%~1"=="" (
    echo Использование: run.bat ^<path_to_tickets.json^>
    echo По умолчанию будет использован файл tickets.json в текущей директории
    java -cp bin FlightAnalyzer tickets.json
) else (
    java -cp bin FlightAnalyzer "%~1"
)