# Bonfie and Girls V3.3 — independent build

Protection/licensing code was removed or neutralized (no LicenseManager,
JarIntegrityVerifier, ArchiveIntegrityVerifier, LicenseServerHandshake,
license screens, or ResourceDecryptMixin). Assets are bundled decrypted.

## Build

    ./compile.sh 8000          # compiles src/main/java against the Prism instance classpath
    python3 build_jar.py       # assembles build/bonfie-3.3-independent.jar

Build requires the PrismLauncher instance at
`~/.local/share/PrismLauncher/instances/1.20.1` and the prepared resource
sources under `/tmp/bonfie` (jar_before_decrypt.jar + decrypted/).

## Output

- `build/bonfie-3.3-independent.jar`
- Installed copy: `~/.local/share/PrismLauncher/instances/1.20.1/minecraft/mods/bonfie-3.3-independent.jar`

Verified: compiles with 0 errors, loads to title screen, enters a world and
initializes the mod (`[Bonfie] Мод инициализирован.`).
