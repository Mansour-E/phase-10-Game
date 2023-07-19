# SEP/MP 2023

## Bedingungen
```java20``` muss installiert sein und in der Pfad-Variable des Systems hinterlegt sein.
Zum Beispiel könnte es so aussehen:
```
C:\Users\<Benutzer>\.jdks\openjdk-20.0.1\bin
```

## Installation und Ausführen
Um Phase10 zu spielen, muss nur die ```Phase10-Client-jar-with-dependencies.jar```-Datei im ```target```-Ordner im Client-Modul heruntergeladen werden.

Um diese dann auszuführen, muss man in der Konsole (in dem Ordner in dem die Datei liegt) nur
```
java -jar Phase10-Client-jar-with-dependencies.jar
```
eingeben und der Phase10-Client sollte sich starten und mit dem Server verbinden.

## Server .jar
Die ```.jar```-Datei des Servers befindet sich im ```target```-Ordner im Server-Modul. Diese wird aber nicht benötigt, da der Server zentral läuft.


### Alternative Dateien
Alternativ sind die ```.jar```-Dateien auch im ```jarDateien```-Ordner zu finden.