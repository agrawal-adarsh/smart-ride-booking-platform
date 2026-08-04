@echo off
setlocal

echo ==========================================
echo Generating Mermaid SVG diagrams...
echo ==========================================

if not exist docs\diagrams\generated (
    mkdir docs\diagrams\generated
)

set SUCCESS=0
set FAILED=0

for %%f in (docs\diagrams\*.mmd) do (
    echo.
    echo Generating %%~nf.svg ...

    mmdc -q ^
    -i "%%f" ^
    -o "docs\diagrams\generated\%%~nf.svg"

    if errorlevel 1 (
        echo [FAILED] %%~nf.mmd
        set /a FAILED+=1
    ) else (
        echo [OK] %%~nf.svg
        set /a SUCCESS+=1
    )
)

echo.
echo ==========================================
echo Generation Summary
echo ==========================================
echo Success : %SUCCESS%
echo Failed  : %FAILED%
echo ==========================================

pause