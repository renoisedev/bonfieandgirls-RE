package ru.bonfiemod.obf;

import net.minecraft.class_2561;

public class qF {
   public final String id;
   public final class_2561 name;
   public final boolean available;
   public qF(String id, class_2561 name, boolean available) { this.id = id; this.name = name; this.available = available; }
   public String id() { return this.id; }
   public class_2561 name() { return this.name; }
   public boolean available() { return this.available; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof qF)) return false; qF o = (qF) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(name, o.name) && available == o.available; }
   @Override public int hashCode() { return java.util.Objects.hash(id, name, available); }
   @Override public String toString() { return "qF[" + "id=" + id + ", " + "name=" + name + ", " + "available=" + available + "]"; }

}
