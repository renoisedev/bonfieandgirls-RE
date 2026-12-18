# bonfie-patcher

Инструменты для локальной модификации JAR `Bonfie-and-GirlsV3.3.jar`:
патчер убирает проверки лицензии, декриптор расшифровывает защищённые ресурсы мода.

## Требования

- JDK 17+
- ASM 9.x: `asm-9.10.1.jar`, `asm-tree-9.10.1.jar`
  (можно взять из `libraries/org/ow2/asm/...` PrismLauncher или Maven Central)

## Сборка

```bash
ASM=/path/to/asm-9.10.1.jar
ASMT=/path/to/asm-tree-9.10.1.jar
mkdir -p build

javac -cp "$ASM:$ASMT" -d build src/BonfiePatcher.java
javac -cp /path/to/Bonfie-and-GirlsV3.3.jar -d build src/BonfieDecryptor.java
```

## 1. Патчер

Патчит прямо в JAR (создаёт резервную копию `.jar.bak`, если её ещё нет):

- `CR#rjhiiymzvlrqvpgt()` → всегда `true` (экран активации не открывается)
- `CS#rsyhvknejruwfmla()` → отключена проверка целостности JAR, `resourceCheck` задаётся константой
- `CM#rmsoxsqnnbfkpdso()` → отключена серверная проверка лицензии при входе

```bash
java -cp "$ASM:$ASMT:build" BonfiePatcher /path/to/Bonfie-and-GirlsV3.3.jar
```

## 2. Декриптор

Расшифровывает ресурсы `BFE1`/`BFE2` (анимации, geo, текстуры сущностей) во временную папку.
Ключ по умолчанию сам вычисляется из `config/bonfie_license.txt` и `config/bonfie_device.key`
(папка `config` ищется рядом с `mods`, либо задаётся через `--config`). Можно передать
готовый ключ через `--key <hex>`.

```bash
JAR=/path/to/Bonfie-and-GirlsV3.3.jar
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted
# или: ... BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --config /path/to/config
# или: ... BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --key <KEY_HEX>
cd /tmp/bonfie-decrypted
zip -u -q "$JAR" -@ < ../bonfie-decrypted.paths.txt
unzip -tq "$JAR"
```

После расшифровки `bonfie_license.txt` и `bonfie_device.key` больше не нужны для
базовых ресурсов мода.
