package ru.bonfiemod.obf;

import java.nio.file.Path;

public class qh {
   public final Path path;
   public final String name;
   public final long bytes;
   public final long modified;
   public final boolean trash;
   public qh(Path path, String name, long bytes, long modified, boolean trash) { this.path = path; this.name = name; this.bytes = bytes; this.modified = modified; this.trash = trash; }
   public Path path() { return this.path; }
   public String name() { return this.name; }
   public long bytes() { return this.bytes; }
   public long modified() { return this.modified; }
   public boolean trash() { return this.trash; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qh)) return false; qh o = (qh) other; return java.util.Objects.equals(path, o.path) && java.util.Objects.equals(name, o.name) && bytes == o.bytes && modified == o.modified && trash == o.trash; }
   @Override public int hashCode() { return java.util.Objects.hash(path, name, bytes, modified, trash); }
   @Override public String toString() { return "qh[" + "path=" + path + ", " + "name=" + name + ", " + "bytes=" + bytes + ", " + "modified=" + modified + ", " + "trash=" + trash + "]"; }

}
