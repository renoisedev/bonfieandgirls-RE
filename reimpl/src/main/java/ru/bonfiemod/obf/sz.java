package ru.bonfiemod.obf;

import java.nio.file.attribute.FileTime;

class sz {
   public final FileTime modified;
   public final long size;
   public final Object fileKey;
   public sz(FileTime modified, long size, Object fileKey) { this.modified = modified; this.size = size; this.fileKey = fileKey; }
   public FileTime modified() { return this.modified; }
   public long size() { return this.size; }
   public Object fileKey() { return this.fileKey; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof sz)) return false; sz o = (sz) other; return java.util.Objects.equals(modified, o.modified) && size == o.size && java.util.Objects.equals(fileKey, o.fileKey); }
   @Override public int hashCode() { return java.util.Objects.hash(modified, size, fileKey); }
   @Override public String toString() { return "sz[" + "modified=" + modified + ", " + "size=" + size + ", " + "fileKey=" + fileKey + "]"; }

}
