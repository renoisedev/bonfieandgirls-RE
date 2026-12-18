package ru.bonfiemod.obf;

import java.util.List;

public class fr {
   public final String id;
   public final String name;
   public final String author;
   public final boolean own;
   public final float length;
   public final boolean loop;
   public final boolean camera;
   public final List<String> cast;
   public final long updated;
   public final int downloads;
   public final String modVersion;
   public fr(String id, String name, String author, boolean own, float length, boolean loop, boolean camera, List<String> cast, long updated, int downloads, String modVersion) { this.id = id; this.name = name; this.author = author; this.own = own; this.length = length; this.loop = loop; this.camera = camera; this.cast = cast; this.updated = updated; this.downloads = downloads; this.modVersion = modVersion; }
   public String id() { return this.id; }
   public String name() { return this.name; }
   public String author() { return this.author; }
   public boolean own() { return this.own; }
   public float length() { return this.length; }
   public boolean loop() { return this.loop; }
   public boolean camera() { return this.camera; }
   public List<String> cast() { return this.cast; }
   public long updated() { return this.updated; }
   public int downloads() { return this.downloads; }
   public String modVersion() { return this.modVersion; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof fr)) return false; fr o = (fr) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(name, o.name) && java.util.Objects.equals(author, o.author) && own == o.own && length == o.length && loop == o.loop && camera == o.camera && java.util.Objects.equals(cast, o.cast) && updated == o.updated && downloads == o.downloads && java.util.Objects.equals(modVersion, o.modVersion); }
   @Override public int hashCode() { return java.util.Objects.hash(id, name, author, own, length, loop, camera, cast, updated, downloads, modVersion); }
   @Override public String toString() { return "fr[" + "id=" + id + ", " + "name=" + name + ", " + "author=" + author + ", " + "own=" + own + ", " + "length=" + length + ", " + "loop=" + loop + ", " + "camera=" + camera + ", " + "cast=" + cast + ", " + "updated=" + updated + ", " + "downloads=" + downloads + ", " + "modVersion=" + modVersion + "]"; }

}
