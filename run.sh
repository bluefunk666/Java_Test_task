#!/bin/bash
if [ $# -eq 0 ]; then
    echo "Использование: ./run.sh <path_to_tickets.json>"
    echo "По умолчанию будет использован файл tickets.json в текущей директории"
    java -cp bin FlightAnalyzer tickets.json
else
    java -cp bin FlightAnalyzer "$1"
fi