package ru.bonfiemod.obf;

import java.nio.file.attribute.FileTime;

record sz(FileTime modified, long size, Object fileKey) {
}
