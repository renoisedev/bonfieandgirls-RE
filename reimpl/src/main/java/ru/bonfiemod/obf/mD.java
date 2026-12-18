package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;

public class mD {
   public final String id;
   public final class_1799 icon;
   public final List<mB> blocks;
   public final String titleKey;
   public mD(String id, class_1799 icon, List<mB> blocks, String titleKey) { this.id = id; this.icon = icon; this.blocks = blocks; this.titleKey = titleKey; }
   public String id() { return this.id; }
   public class_1799 icon() { return this.icon; }
   public List<mB> blocks() { return this.blocks; }
   public String titleKey() { return this.titleKey; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mD)) return false; mD o = (mD) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(icon, o.icon) && java.util.Objects.equals(blocks, o.blocks) && java.util.Objects.equals(titleKey, o.titleKey); }
   @Override public int hashCode() { return java.util.Objects.hash(id, icon, blocks, titleKey); }
   @Override public String toString() { return "mD[" + "id=" + id + ", " + "icon=" + icon + ", " + "blocks=" + blocks + ", " + "titleKey=" + titleKey + "]"; }

   public mD(String id, class_1799 icon, List<mB> blocks) {
      this(id, icon, blocks, "bonfie.guide.chapter." + (id));
   }
}
