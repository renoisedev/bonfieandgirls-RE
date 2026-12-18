package ru.bonfiemod.obf;

import net.minecraft.class_1299;
import net.minecraft.class_1792;
import net.minecraft.class_1937;
import net.minecraft.class_1959;
import net.minecraft.class_5321;
import java.lang.invoke.MethodHandle;
import java.lang.runtime.ObjectMethods;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.KN;
import ru.bonfiemod.obf.KO;

public class KP {
   public final String id;
   public final KN kind;
   public final class_1792 item;
   public final class_5321<class_1959> biome;
   public final class_5321<class_1937> dimension;
   public final class_1299<?> boss;
   public final KO target;
   public KP(String id, KN kind, class_1792 item, class_5321<class_1959> biome, class_5321<class_1937> dimension, class_1299<?> boss, KO target) { this.id = id; this.kind = kind; this.item = item; this.biome = biome; this.dimension = dimension; this.boss = boss; this.target = target; }
   public String id() { return this.id; }
   public KN kind() { return this.kind; }
   public class_1792 item() { return this.item; }
   public class_5321<class_1959> biome() { return this.biome; }
   public class_5321<class_1937> dimension() { return this.dimension; }
   public class_1299<?> boss() { return this.boss; }
   public KO target() { return this.target; }
   @Override public boolean equals(Object other) { if (this == other) return true; if (!(other instanceof KP)) return false; KP o = (KP) other; return java.util.Objects.equals(id, o.id) && java.util.Objects.equals(kind, o.kind) && java.util.Objects.equals(item, o.item) && java.util.Objects.equals(biome, o.biome) && java.util.Objects.equals(dimension, o.dimension) && java.util.Objects.equals(boss, o.boss) && java.util.Objects.equals(target, o.target); }
   @Override public int hashCode() { return java.util.Objects.hash(id, kind, item, biome, dimension, boss, target); }
   @Override public String toString() { return "KP[" + "id=" + id + ", " + "kind=" + kind + ", " + "item=" + item + ", " + "biome=" + biome + ", " + "dimension=" + dimension + ", " + "boss=" + boss + ", " + "target=" + target + "]"; }

   public static final int HIGH_Y = 200;
   public static final int DEEP_Y = -40;

   public String askKey(String string) {
        return ("bonfie.wish." + ((String)this.id) + "." + (string));
    }

   public String doneKey(String string) {
        return ("bonfie.wish_done." + ((String)this.id) + "." + (string));
    }

   public static KP visitBiome(String id, class_5321<class_1959> biome) {
      return new KP(id, KN.VISIT, null, biome, null, null, KO.BIOME);
   }

   public static KP deed(String id, KO target) {
      return new KP(id, KN.DEED, null, null, null, null, target);
   }

   public boolean isAvailable(GirlEntity girl) {
      return this.target != KO.FURNISH || girl.getHomePos().isPresent();
   }

   public static KP visitVillage(String id) {
      return new KP(id, KN.VISIT, null, null, null, null, KO.VILLAGE);
   }

   public static KP situation(String id, KO target) {
      return new KP(id, KN.VISIT, null, null, null, null, target);
   }

   public static KP defeat(String id, class_1299<?> boss) {
      return new KP(id, KN.DEED, null, null, null, boss, KO.BOSS);
   }

   public static KP visitDimension(String id, class_5321<class_1937> dimension) {
      return new KP(id, KN.VISIT, null, null, dimension, null, KO.DIMENSION);
   }

   public static KP bring(String id, class_1792 item) {
      return new KP(id, KN.BRING, item, null, null, null, KO.NONE);
   }
}
