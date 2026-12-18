package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.List;
import net.minecraft.class_1799;

public class mC {
   public final String id;
   public final class_1799 icon;
   public final List<mD> chapters;
   public mC(String id, class_1799 icon, List<mD> chapters) { this.id = id; this.icon = icon; this.chapters = chapters; }
   public String id() { return this.id; }
   public class_1799 icon() { return this.icon; }
   public List<mD> chapters() { return this.chapters; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof mC)) return false; mC o = (mC) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(icon, o.icon) && java.util.Objects.equals(chapters, o.chapters); }
   @Override public int hashCode() { return java.util.Objects.hash(id, icon, chapters); }
   @Override public String toString() { return "mC[" + "id=" + id + ", " + "icon=" + icon + ", " + "chapters=" + chapters + "]"; }

   public String titleKey() {
      return "bonfie.guide.category." + (this.id);
   }
}
