@echo off
rem Abre Patitas Felices con doble clic (primero hay que compilar con: mvn clean package).
cd /d "%~dp0"

if not exist "target\veterinaria-2.0.jar" (
    echo No se encontro target\veterinaria-2.0.jar
    echo Primero compila el proyecto con:  mvn clean package
    pause
    exit /b 1
)

start "" javaw -jar "target\veterinaria-2.0.jar"
