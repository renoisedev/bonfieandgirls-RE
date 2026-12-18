package ru.bonfiemod.obf;

import java.util.List;
import net.minecraft.class_2248;

public class Is {
   public final String id;
   public final class_2248 base;
   public final class_2248 polished;
   public final class_2248 bricks;
   public final List<class_2248> all;
   public Is(String id, class_2248 base, class_2248 polished, class_2248 bricks, List<class_2248> all) { this.id = id; this.base = base; this.polished = polished; this.bricks = bricks; this.all = all; }
   public String id() { return this.id; }
   public class_2248 base() { return this.base; }
   public class_2248 polished() { return this.polished; }
   public class_2248 bricks() { return this.bricks; }
   public List<class_2248> all() { return this.all; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof Is)) return false; Is o = (Is) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(base, o.base) && java.util.Objects.equals(polished, o.polished) && java.util.Objects.equals(bricks, o.bricks) && java.util.Objects.equals(all, o.all); }
   @Override public int hashCode() { return java.util.Objects.hash(id, base, polished, bricks, all); }
   @Override public String toString() { return "Is[" + "id=" + id + ", " + "base=" + base + ", " + "polished=" + polished + ", " + "bricks=" + bricks + ", " + "all=" + all + "]"; }

}
