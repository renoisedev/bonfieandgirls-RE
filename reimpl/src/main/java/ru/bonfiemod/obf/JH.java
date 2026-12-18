package ru.bonfiemod.obf;

import java.util.EnumMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import net.minecraft.class_1297;
import net.minecraft.class_1299;
import net.minecraft.class_1308;
import net.minecraft.class_1923;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2680;
import net.minecraft.class_2960;
import net.minecraft.class_3730;
import net.minecraft.class_5281;
import net.minecraft.class_5819;
import net.minecraft.class_7923;
import net.minecraft.class_2338.class_2339;
import org.slf4j.LoggerFactory;

public final class JH {
   static final class_2680 AIR = class_2246.field_10124.method_9564();
   static final Map<Kd, JE> PLANS = new WeakHashMap<>();
   static final int FLOOR_LIMIT = -58;

   static void spawnBear(class_5281 world, class_2338 den) {
      class_1299<?> var2 = (class_1299)class_7923.field_41177.method_17966(new class_2960("bonfie", "brown_bear")).orElse(null);
      if (var2 != null) {
         class_1297 var3 = var2.method_5883(world.method_8410());
         if (var3 != null) {
            var3.method_5808(den.method_10263() + 0.5, den.method_10264(), den.method_10260() + 0.5, world.method_8409().method_43057() * 360.0F, 0.0F);
            if (var3 instanceof class_1308 var4) {
               var4.method_5943(world, world.method_8404(den), class_3730.field_16474, null, null);
               var4.method_5971();
            }

            if (var3 instanceof IS var5) {
               var5.setDen(den);
            }

            world.method_8649(var3);
         }
      }
   }

   static void safely(Runnable build, String what) {
      try {
         build.run();
      } catch (RuntimeException var3) {
         LoggerFactory.getLogger("bonfie").error("Виртуальное пространство: постройка «{}» не начерчена", what, var3);
      }
   }

   JH() {
   }

   public static String summary(Kd terrain) {
      JE var1 = plan(terrain);
      int var2 = 0;

      for (Map var4 : var1.blocks.values()) {
         var2 += var4.size();
      }

      EnumMap<HP, Integer> var10 = new EnumMap<>(HP.class);
      StringBuilder var11 = new StringBuilder();

      for (List<Jz> var6 : var1.chests.values()) {
         for (Jz var8 : var6) {
            var10.merge(var8.kind(), 1, Integer::sum);
            if ((Integer)var10.get(var8.kind()) == 1) {
               var11.append("\n first ")
                  .append(var8.kind().id)
                  .append(" chest ")
                  .append(var8.pos().method_10263())
                  .append(' ')
                  .append(var8.pos().method_10264())
                  .append(' ')
                  .append(var8.pos().method_10260());
            }
         }
      }

      StringBuilder var12 = new StringBuilder("plan blocks " + var2 + " chests " + var10);

      for (List var14 : var1.bears.values()) {
         for (class_2338 var9 : (Iterable<class_2338>)(var14)) {
            var12.append("\nbear den ").append(var9.method_10263()).append(' ').append(var9.method_10264()).append(' ').append(var9.method_10260());
         }
      }

      return var12.append((CharSequence)var11).toString();
   }

   static JB frameFacingCentre(JS s) {
      return new JB(s.x(), s.z(), JB.toward(s.x(), s.z(), 0, 0));
   }

   static void place(class_5281 world, Kd terrain, class_1923 cp) {
      JE var3 = plan(terrain);
      long var4 = cp.method_8324();
      Map<java.lang.Long, net.minecraft.class_2680> var6 = var3.blocks.get(var4);
      class_2339 var7 = new class_2339();
      if (var6 != null) {
         for (Entry var9 : var6.entrySet()) {
            world.method_8652(var7.method_16363((Long)var9.getKey()), (class_2680)var9.getValue(), 2);
         }
      }

      List var12 = var3.chests.get(var4);
      if (var12 != null) {
         for (Jz var10 : (Iterable<Jz>)(var12)) {
            class_5819 var11 = class_5819.method_43049(
               Ju.hash(terrain.seed ^ 806487L, var10.pos().method_10263(), var10.pos().method_10260() * 31 + var10.pos().method_10264())
            );
            HQ.place(world, var10.pos(), var10.facing(), var10.kind(), var11);
         }
      }

      List var14 = var3.bears.get(var4);
      if (var14 != null) {
         for (class_2338 var16 : (Iterable<class_2338>)(var14)) {
            spawnBear(world, var16);
         }
      }
   }

   static boolean near(JW layout, int x, int z, int margin) {
      for (List<JS> var5 : List.of(layout.citadels, layout.mines, layout.palaces, layout.tombs, layout.bearDens, layout.sacredTrees)) {
         for (JS var7 : var5) {
            if (Math.hypot(x - var7.x(), z - var7.z()) < var7.radius() + 3 + margin) {
               return true;
            }
         }
      }

      return false;
   }

   static JE plan(Kd terrain) {
      synchronized (PLANS) {
         JE var2 = PLANS.get(terrain);
         if (var2 != null) {
            return var2;
         } else {
            JE var3 = new JE();
            JW var4 = terrain.layout;

            for (JS var6 : var4.palaces) {
               safely(() -> new JD(terrain, var3, var6).build(), "palace");
            }

            for (JS var17 : var4.tombs) {
               safely(() -> new JG(terrain, var3, var17).build(), "tomb");
            }

            for (JS var18 : var4.bearDens) {
               safely(() -> new Jx(terrain, var3, var18).build(), "bear");
            }

            for (JS var19 : var4.citadels) {
               safely(() -> new JA(terrain, var3, var19).build(), "citadel");
            }

            for (JS var20 : var4.sacredTrees) {
               safely(() -> new JF(terrain, var3, var20).build(), "sacred tree");
            }

            int var16 = 0;

            for (JS var7 : var4.mines) {
               long var8 = 201701L + var16++;
               safely(() -> new JC(terrain, var3, var7, var8).build(), "mine");
            }

            PLANS.put(terrain, var3);
            return var3;
         }
      }
   }
}
