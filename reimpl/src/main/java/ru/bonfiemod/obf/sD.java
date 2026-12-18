package ru.bonfiemod.obf;

import java.nio.file.Path;
import java.nio.file.attribute.FileTime;

public class sD {
   public final Path path;
   public final FileTime modified;
   public final long size;
   public final String signature;
   public final String resourceCheck;
   public sD(Path path, FileTime modified, long size, String signature, String resourceCheck) { this.path = path; this.modified = modified; this.size = size; this.signature = signature; this.resourceCheck = resourceCheck; }
   public Path path() { return this.path; }
   public FileTime modified() { return this.modified; }
   public long size() { return this.size; }
   public String signature() { return this.signature; }
   public String resourceCheck() { return this.resourceCheck; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof sD)) return false; sD o = (sD) other; return java.util.Objects.equals(path, o.path) && java.util.Objects.equals(modified, o.modified) && size == o.size && java.util.Objects.equals(signature, o.signature) && java.util.Objects.equals(resourceCheck, o.resourceCheck); }
   @Override public int hashCode() { return java.util.Objects.hash(path, modified, size, signature, resourceCheck); }
   @Override public String toString() { return "sD[" + "path=" + path + ", " + "modified=" + modified + ", " + "size=" + size + ", " + "signature=" + signature + ", " + "resourceCheck=" + resourceCheck + "]"; }

}
