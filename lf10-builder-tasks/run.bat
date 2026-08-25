@echo off
setlocal enabledelayedexpansion

for /f "tokens=*" %%i in ('docker images -q java-workshop 2^>nul') do set IMAGE_ID=%%i

if "%IMAGE_ID%"=="" (
    echo Building Docker image for the first time...
    docker build -t java-workshop .
)

set TASK=%~1
if "%TASK%"=="" set TASK=1

set TASK_NUM=0%TASK%
set TASK_NUM=%TASK_NUM:~-2%

set MAIN_CLASS=workshop.task%TASK_NUM%.Task%TASK_NUM%

echo --- Running Task %TASK_NUM% (%MAIN_CLASS%) inside Docker ---

docker run --rm ^
  -v "%cd%/src:/workspace/src" ^
  java-workshop -PmainClass="%MAIN_CLASS%"

endlocal