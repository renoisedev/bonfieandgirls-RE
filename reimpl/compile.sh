#!/bin/bash
set -e
ROOT="$(cd "$(dirname "$0")" && pwd)"
INST="${BONFIE_INSTANCE:-/home/alex/.local/share/PrismLauncher/instances/1.20.1/minecraft}"
MC="${BONFIE_MC_JAR:-/tmp/client-intermediary-compile.jar}"
LIBS=$(find /home/alex/.local/share/PrismLauncher/libraries -name '*.jar' ! -path '*/com/mojang/minecraft/*' ! -path '*/com/mojang/authlib/*' | tr '\n' ':')
LIBS="${LIBS}/home/alex/.local/share/PrismLauncher/libraries/com/mojang/authlib/4.0.43/authlib-4.0.43.jar:"
PM=$(find "$INST/.fabric/processedMods" -name '*.jar' | tr '\n' ':')
MODS="$INST/mods/geckolib-fabric-1.20.1-4.8.6.jar:$INST/mods/player-animation-lib-fabric-1.0.2-rc1+1.20.jar"
export CP="$MC:$LIBS$PM$MODS:/home/alex/.gradle/caches/modules-2/files-2.1/org.jetbrains/annotations/23.0.0/8cc20c07506ec18e0834947b84a864bfc094484e/annotations-23.0.0.jar"
mkdir -p "$ROOT/build/classes"
javac --release 17 -encoding UTF-8 -proc:none -nowarn -Xmaxerrs "${1:-2000}" -cp "$CP" -d "$ROOT/build/classes" $(find "$ROOT/src/main/java" -name '*.java') > "$ROOT/javac-errors.log" 2>&1 || true
grep -c 'error:' "$ROOT/javac-errors.log" || true
