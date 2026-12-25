# Bonfie Patcher & Deobfuscation Toolkit

**English** · [Русский](#русская-версия)

A small toolkit for the **Bonfie and Girls V3.3** Fabric 1.20.1 mod JAR:
patch license gates, decrypt protected resources, and browse the decompiled/deobfuscated Java source.

> Repository contents are intended for personal use with your own licensed copy of the mod.
> Do not redistribute the original mod JAR or its assets.

---

## Contents

| Path | Description |
| --- | --- |
| `src/BonfiePatcher.java` | ASM-based patcher for `Bonfie-and-GirlsV3.3.jar` |
| `src/BonfiePatcher34.java` | ASM-based patcher for `Bonfie-and-GirlsV3.4.jar` (separate targets) |
| `src/BonfieDecryptor.java` | Decryptor for `BFE1`/`BFE2` protected resources |
| `deobf/` | Decompiled and deobfuscated Java source (2,266 files) |
| `bonfie-decrypted-assets.zip` | Decrypted base assets (863 files, paths under `assets/bonfie/...`) |
| `reimpl/` | Independent buildable reimplementation source (protection/license code removed) |

## Requirements

- JDK 17+
- [ASM](https://asm.ow2.io/) 9.x: `asm` and `asm-tree` (for the patcher only)
- The original (or patched) `Bonfie-and-GirlsV3.3.jar` on the classpath when running the decryptor

---

## 1. Patcher

The patcher rewrites three methods directly inside the JAR:

| Original class/method | Deobfuscated name | Effect |
| --- | --- | --- |
| `CR#rjhiiymzvlrqvpgt()` | `LicenseManager.isActive()` | Always returns `true`; the blocking license screen is never opened automatically |
| `CS#rsyhvknejruwfmla()` | `JarIntegrityVerifier.ensureVerified()` | Skips JAR signature/hash verification and supplies a valid `CV` with `resourceCheck = a07c87412f62b06f` |
| `CM#rmsoxsqnnbfkpdso()` | `LicenseServerHandshake.register()` | Replaces the server-side license challenge/kick handler with a no-op |

A backup is created next to the JAR as `Bonfie-and-GirlsV3.3.jar.bak` (unless it already exists).

### Build

```bash
ASM=/path/to/asm-9.10.1.jar
ASM_TREE=/path/to/asm-tree-9.10.1.jar

javac -cp "$ASM:$ASM_TREE" -d build src/BonfiePatcher.java
```

### Usage

```bash
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher /path/to/Bonfie-and-GirlsV3.3.jar
# optional: skip creating .jar.bak
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher /path/to/Bonfie-and-GirlsV3.3.jar --no-backup
```

### V3.4 patcher (separate)

`BonfiePatcher34` is a separate class for V3.4; do not use the V3.3 patcher on V3.4 because the obfuscation mapping changed completely.

| V3.4 class/method | Deobfuscated equivalent | Effect |
| --- | --- | --- |
| `aba#rzethycczhnpyics()` | `LicenseManager.isActive()` | Always returns `true` |
| `tN#rdpgeoxkbwrhlfts()` | `JarIntegrityVerifier.ensureVerified()` | Skips archive verification and sets `lX` (`CV`) with `mod:bonfie`, `3.4`, `4298b4cd3193c707`, 14972 entries |
| `RY#rdnwlatrpxjtkiqn()` | `LicenseServerHandshake.register()` | No-op; server-side license challenge/kick handlers are not registered |
| `ZU#isLicensed(String)` / `ZU#state(kH)` | `DlcManager.isLicensed` / `DlcManager.state` | Any DLC archive found in `Bonfie_DLC` is treated as licensed/active; only explicit disable is honoured |
| `mp#active()` | `LicenseStatus.active()` | Always returns `true` |

Build and run:

```bash
ASM=/path/to/asm-9.10.1.jar
ASM_TREE=/path/to/asm-tree-9.10.1.jar

javac -cp "$ASM:$ASM_TREE" -d build src/BonfiePatcher34.java
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher34 "/path/to/Bonfie-and-GirlsV3.4.jar"
# optional: skip creating .jar.bak
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher34 "/path/to/Bonfie-and-GirlsV3.4.jar" --no-backup
```

A backup is created next to the JAR as `Bonfie-and-GirlsV3.4.jar.bak` (unless it already exists).

---

## 2. Decryptor

Decrypts resources with `BFE1`/`BFE2` headers (animations, GeckoLib models, entity textures) and validates the result (`json`/`bbmodel`/`png`).

The 16-byte resource key is derived automatically from:

- `config/bonfie_license.txt`
- `config/bonfie_device.key`

and verified against `bonfie_resenc.check`. The `config` folder is auto-detected at `../config` relative to `mods/`, or can be passed explicitly. A ready hex key can be passed with `--key`.

### Build

```bash
JAR=/path/to/Bonfie-and-GirlsV3.3.jar
javac -cp "$JAR" -d build src/BonfieDecryptor.java
```

### Usage

```bash
# automatic key derivation from ../config next to mods/
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted

# explicit config directory
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --config /path/to/config

# explicit key
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --key <KEY_HEX>
```

Write the decrypted files back into the JAR:

```bash
cd /tmp/bonfie-decrypted
zip -u -q "$JAR" -@ < ../bonfie-decrypted.paths.txt
unzip -tq "$JAR"
```

After all `BFE1`/`BFE2` entries are decrypted, the mod's resource wrapper passes them through unchanged; `bonfie_license.txt` and `bonfie_device.key` are no longer required for base resources.

---

## 3. Deobfuscated source

`deobf/` contains all 2,266 decompiled classes with the following automated cleanup applied:

- removed 2,007 constant-holder/string-noise classes;
- folded 684,091 `const_*` constants and decrypted 30,015 string literals;
- removed decrypt methods, empty string-init helpers, random `String[]` holders and watermark annotations/fields;
- restored method parameter names from `MethodParameters` (Vineflower after stripping the renamed `LocalVariableTable`);
- renamed the core license/integrity/UI/entity classes and their methods/fields.

### Key class renames

| Original | Renamed |
| --- | --- |
| `CR` | `LicenseManager` |
| `CS` | `JarIntegrityVerifier` |
| `CW` | `ArchiveIntegrityVerifier` |
| `CM` | `LicenseServerHandshake` |
| `sB` | `DlcManager` |
| `gt` | `LicenseScreen` |
| `kY` | `ActivationScreen` |
| `tj` | `GirlEntity` |
| `ge` | `ActivationCodeClipboard` |
| `gs` | `LicenseRoute` |
| `kX` | `PendingDlcReload` |
| `kW` | `ActivationLayout` |

### Limitations

- Original local variable names were erased from `LocalVariableTable`; they appear as `varN`.
- Obuscated class names and private method names outside the renamed key classes were not recovered automatically.
- A few files contain Vineflower comments about unsimplified enum switches; the code remains readable.
- Decompiled sources are for reference and will not compile standalone without the remapped Minecraft/Fabric classes.

---

## 4. Independent reimplementation (`reimpl/`)

`reimpl/` is a complete, compilable source tree of **Bonfie and Girls V3.3** with the protection/license layer removed:

- removed `LicenseManager`, `JarIntegrityVerifier`, `ArchiveIntegrityVerifier`, `LicenseServerHandshake`, license/activation screens, integrity checks and `ResourceDecryptMixin`;
- DLC licensing gates disabled, DLC manager kept functional;
- all 863 decrypted base assets are bundled as plain files;
- title screen footer credit: `v3.3 reimplementation by 0xcds4r`.

### Build

```bash
cd reimpl
./compile.sh 8000        # javac --release 17; must print 0 errors
python3 build_jar.py     # assembles build/bonfie-3.3-independent.jar
```

The scripts expect the PrismLauncher 1.20.1 instance at
`~/.local/share/PrismLauncher/instances/1.20.1` and the prepared resource inputs in `/tmp/bonfie`:
`jar_before_decrypt.jar` (non-class resources) and `decrypted/` (decrypted overlays). Paths can be adjusted in the scripts.

### Verified

- `javac`: 0 errors (2,499 classes);
- client reaches the title screen and loads an existing world;
- mod initialization logs `[Bonfie] Мод инициализирован.`;
- no protection/license classes are present in the built JAR.

The built 515 MB JAR is intentionally not committed; only source and build scripts are tracked.

---

# Русская версия

**Bonfie Patcher & Deobfuscation Toolkit** — набор инструментов для JAR-мода **Bonfie and Girls V3.3** (Fabric 1.20.1):
патчер лицензионных проверок, декриптор защищённых ресурсов и деобфусцированные исходники.

> Материалы предназначены для личного использования с вашей собственной лицензионной копией мода.
> Не распространяйте оригинальный JAR мода и его ассеты.

## Содержимое

| Путь | Описание |
| --- | --- |
| `src/BonfiePatcher.java` | Патчер JAR на ASM для V3.3 |
| `src/BonfiePatcher34.java` | Патчер JAR на ASM для V3.4 (отдельные цели) |
| `src/BonfieDecryptor.java` | Декриптор ресурсов `BFE1`/`BFE2` |
| `deobf/` | Деобфусцированные исходники (2 266 `.java`-файлов) |
| `bonfie-decrypted-assets.zip` | Расшифрованные базовые ассеты (863 файла, пути `assets/bonfie/...`) |
| `reimpl/` | Независимые собираемые исходники без защитного/лицензионного кода |

## Требования

- JDK 17+
- ASM 9.x: `asm` и `asm-tree` (только для патчера)
- Оригинальный `Bonfie-and-GirlsV3.3.jar` в classpath при запуске декриптора

---

## 1. Патчер

Патчит три метода прямо внутри JAR:

| Класс/метод в JAR | Имя после деобфускации | Что делает патч |
| --- | --- | --- |
| `CR#rjhiiymzvlrqvpgt()` | `LicenseManager.isActive()` | Всегда `true`; блокирующий экран лицензии больше не открывается автоматически |
| `CS#rsyhvknejruwfmla()` | `JarIntegrityVerifier.ensureVerified()` | Отключает проверку подписи/хешей JAR и задаёт `CV` с `resourceCheck = a07c87412f62b06f` |
| `CM#rmsoxsqnnbfkpdso()` | `LicenseServerHandshake.register()` | Отключает серверный challenge/kick лицензии |

Резервная копия создаётся рядом как `Bonfie-and-GirlsV3.3.jar.bak` (если её ещё нет).

### Сборка и запуск

```bash
ASM=/path/to/asm-9.10.1.jar
ASM_TREE=/path/to/asm-tree-9.10.1.jar

javac -cp "$ASM:$ASM_TREE" -d build src/BonfiePatcher.java

java -cp "$ASM:$ASM_TREE:build" BonfiePatcher /path/to/Bonfie-and-GirlsV3.3.jar
# опционально: без создания .jar.bak
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher /path/to/Bonfie-and-GirlsV3.3.jar --no-backup
```

### Патчер для V3.4 (отдельный)

`BonfiePatcher34` — отдельный класс для V3.4; старый патчер для V3.3 на V3.4 не использовать: обфускация и имена классов полностью изменились.

| Класс/метод V3.4 | Аналог после деобфускации | Что делает патч |
| --- | --- | --- |
| `aba#rzethycczhnpyics()` | `LicenseManager.isActive()` | Всегда возвращает `true` |
| `tN#rdpgeoxkbwrhlfts()` | `JarIntegrityVerifier.ensureVerified()` | Пропускает проверку архива и задаёт `lX` (`CV`) с `mod:bonfie`, `3.4`, `4298b4cd3193c707`, 14972 записи |
| `RY#rdnwlatrpxjtkiqn()` | `LicenseServerHandshake.register()` | No-op; серверные обработчики challenge/kick не регистрируются |
| `ZU#isLicensed(String)` / `ZU#state(kH)` | `DlcManager.isLicensed` / `DlcManager.state` | Любой DLC-архив из `Bonfie_DLC` считается лицензированным и активным; учитывается только ручное отключение |
| `mp#active()` | `LicenseStatus.active()` | Всегда возвращает `true` |

Сборка и запуск:

```bash
ASM=/path/to/asm-9.10.1.jar
ASM_TREE=/path/to/asm-tree-9.10.1.jar

javac -cp "$ASM:$ASM_TREE" -d build src/BonfiePatcher34.java
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher34 "/path/to/Bonfie-and-GirlsV3.4.jar"
# опционально: без создания .jar.bak
java -cp "$ASM:$ASM_TREE:build" BonfiePatcher34 "/path/to/Bonfie-and-GirlsV3.4.jar" --no-backup
```

Резервная копия создаётся рядом как `Bonfie-and-GirlsV3.4.jar.bak` (если её ещё нет).

---

## 2. Декриптор

Расшифровывает ресурсы с заголовками `BFE1`/`BFE2` (анимации, модели GeckoLib, текстуры сущностей) и проверяет результат (`json`/`bbmodel`/`png`).

16-байтный ключ ресурсов автоматически вычисляется из:

- `config/bonfie_license.txt`
- `config/bonfie_device.key`

и сверяется с `bonfie_resenc.check`. Папка `config` ищется как `../config` рядом с `mods/`, либо задаётся через `--config`. Готовый hex-ключ можно передать через `--key`.

### Сборка и запуск

```bash
JAR=/path/to/Bonfie-and-GirlsV3.3.jar
javac -cp "$JAR" -d build src/BonfieDecryptor.java

# автовычисление ключа из ../config рядом с mods/
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted

# явная папка config
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --config /path/to/config

# явный ключ
java -Xmx2G -cp "$JAR:build" BonfieDecryptor "$JAR" /tmp/bonfie-decrypted --key <KEY_HEX>
```

Записать расшифрованные файлы обратно в JAR:

```bash
cd /tmp/bonfie-decrypted
zip -u -q "$JAR" -@ < ../bonfie-decrypted.paths.txt
unzip -tq "$JAR"
```

После расшифровки всех записей `BFE1`/`BFE2` обёртка ресурсов мода пропускает их без изменений — `bonfie_license.txt` и `bonfie_device.key` больше не нужны для базовых ресурсов.

---

## 3. Деобфусцированные исходники

`deobf/` — все 2 266 классов после автоматической очистки:

- удалены 2 007 классов-держателей констант и строкового шума;
- свёрнуты 684 091 констант `const_*` и расшифрованы 30 015 строковых литералов;
- удалены decrypt-методы, пустые init-хелперы, случайные `String[]`-поля и watermark-аннотации/поля;
- имена аргументов восстановлены из `MethodParameters` (Vineflower после удаления переименованной `LocalVariableTable`);
- переименованы ключевые классы лицензий/целостности/UI/сущностей и их методы/поля.

### Переименованные ключевые классы

| Было | Стало |
| --- | --- |
| `CR` | `LicenseManager` |
| `CS` | `JarIntegrityVerifier` |
| `CW` | `ArchiveIntegrityVerifier` |
| `CM` | `LicenseServerHandshake` |
| `sB` | `DlcManager` |
| `gt` | `LicenseScreen` |
| `kY` | `ActivationScreen` |
| `tj` | `GirlEntity` |
| `ge` | `ActivationCodeClipboard` |
| `gs` | `LicenseRoute` |
| `kX` | `PendingDlcReload` |
| `kW` | `ActivationLayout` |

### Ограничения

- Исходные имена локальных переменных стёрты из `LocalVariableTable` — в коде это `varN`.
- Короткие имена классов и приватных методов вне переименованных ключевых классов автоматически не восстановлены.
- В части файлов остались комментарии Vineflower о не упрощённых enum-switch; код при этом читаемый.
- Исходники не соберутся отдельно без ремапленных классов Minecraft/Fabric.

---

## 4. Независимая пересборка (`reimpl/`)

`reimpl/` — полное собираемое дерево исходников **Bonfie and Girls V3.3**, из которого удалён защитный/лицензионный слой:

- удалены `LicenseManager`, `JarIntegrityVerifier`, `ArchiveIntegrityVerifier`, `LicenseServerHandshake`, экраны лицензии/активации, проверки целостности и `ResourceDecryptMixin`;
- лицензионные проверки DLC отключены, сам DLC-менеджер оставлен рабочим;
- все 863 расшифрованных базовых ассета вшиваются как обычные файлы;
- подпись внизу титульного экрана: `v3.3 reimplementation by 0xcds4r`.

### Сборка

```bash
cd reimpl
./compile.sh 8000        # javac --release 17; должно вывести 0 ошибок
python3 build_jar.py     # соберёт build/bonfie-3.3-independent.jar
```

Скрипты рассчитаны на инстанс PrismLauncher 1.20.1 в
`~/.local/share/PrismLauncher/instances/1.20.1` и подготовленные ресурсы в `/tmp/bonfie`:
`jar_before_decrypt.jar` (не-class ресурсы) и `decrypted/` (расшифрованные файлы поверх). Пути при необходимости поправьте в скриптах.

### Проверено

- `javac`: 0 ошибок (2 499 классов);
- клиент доходит до титульного экрана и загружает существующий мир;
- инициализация мода пишет `[Bonfie] Мод инициализирован.`;
- в собранном JAR отсутствуют защитные/лицензионные классы.

Готовый JAR на 515 МБ намеренно не закоммичен; в репозитории лежат только исходники и скрипты сборки.
