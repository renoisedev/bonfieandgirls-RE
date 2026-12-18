package ru.bonfiemod.obf;

import java.nio.file.Path;

public record qh(Path path, String name, long bytes, long modified, boolean trash) {
}
