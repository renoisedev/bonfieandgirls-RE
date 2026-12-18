package ru.bonfiemod.obf;

import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

public record sD(Path path, FileTime modified, long size, String signature, String resourceCheck) {
}
