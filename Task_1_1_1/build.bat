@echo off
setlocal

set SRC_DIR=src\main\java
set OUT_DIR=out
set DOC_DIR=docs
set JAR_FILE=heapsort.jar

if exist %OUT_DIR% rmdir /s /q %OUT_DIR%
if exist %DOC_DIR% rmdir /s /q %DOC_DIR%
mkdir %OUT_DIR%
mkdir %DOC_DIR%

echo ==^> Компиляция
dir /s /b %SRC_DIR%\*.java > sources.txt
javac -encoding UTF-8 -d %OUT_DIR% @sources.txt
del sources.txt

echo ==^> Javadoc
dir /s /b %SRC_DIR%\*.java > sources.txt
javadoc -encoding UTF-8 -d %DOC_DIR% -Xdoclint:none -quiet @sources.txt
del sources.txt

echo ==^> Сборка jar
jar cfe %JAR_FILE% heapsort.Main -C %OUT_DIR% .

echo ==^> Запуск
java -jar %JAR_FILE%

echo Готово: %JAR_FILE%, документация: %DOC_DIR%\
endlocal