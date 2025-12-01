@echo off
echo Compilando o projeto...

REM Compila todos os arquivos .java dentro de src
javac -d bin src\br\edu\sistema\*.java

if %errorlevel% neq 0 (
    echo Erro na compilação. Verifique os arquivos.
    pause
    exit /b
)

echo Compilação concluída com sucesso.
echo Executando o programa...

REM Executa a classe Main a partir do diretório bin
java -cp bin br.edu.sistema.Main

pause