package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_2960;

class la {
   public final String id;
   public final String name;
   public final String description;
   public final String image;
   public final sE pack;
   public la(String id, String name, String description, String image, sE pack) { this.id = id; this.name = name; this.description = description; this.image = image; this.pack = pack; }
   public String id() { return this.id; }
   public String name() { return this.name; }
   public String description() { return this.description; }
   public String image() { return this.image; }
   public sE pack() { return this.pack; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof la)) return false; la o = (la) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(name, o.name) && java.util.Objects.equals(description, o.description) && java.util.Objects.equals(image, o.image) && java.util.Objects.equals(pack, o.pack); }
   @Override public int hashCode() { return java.util.Objects.hash(id, name, description, image, pack); }
   @Override public String toString() { return "la[" + "id=" + id + ", " + "name=" + name + ", " + "description=" + description + ", " + "image=" + image + ", " + "pack=" + pack + "]"; }

   boolean installed() {
      return this.pack != null;
   }

   class_2960 picture() {
      return this.image == null
         ? (this.pack == null ? null : cO.iconOf(this.pack))
         : new class_2960(
            "bonfie", "textures/gui/dlc/" + (this.image) + ".png"
         );
   }
}
