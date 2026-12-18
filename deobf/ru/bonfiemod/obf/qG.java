package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.minecraft.class_156;
import net.minecraft.class_2561;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_5250;
import ru.bonfiemod.entity.companion.CompanionVariant;
import ru.bonfiemod.entity.companion.GirlStyle;
import software.bernie.geckolib.cache.GeckoLibCache;

public final class qG {
   private static Object cachedModels;
   public static final List<String> DEFAULTS = List.of("bonfie", "frenni", "fexa", "chiku");
   public static final int SLOTS = 4;
   private static long checkedAt;
   public static final String ORIGINAL = "original";
   private static List<String> cachedGirls = List.of();

   public static String girlAt(int slot) {
      return selectedGirls().get(Math.floorMod(slot, 4));
   }

   public static List<String> selectedGirls() {
      return resolve(cI.getTitleGirls(), availableGirls());
   }

   public static List<String> availableGirls() {
      Map var0 = GeckoLibCache.getBakedModels();
      long var1 = class_156.method_658();
      if (var0 == cachedModels && var1 - checkedAt < 1000L) {
         return cachedGirls;
      } else {
         cachedModels = var0;
         checkedAt = var1;
         LinkedHashSet var3 = new LinkedHashSet();

         for (String var5 : DEFAULTS) {
            if (hasResources(var5)) {
               var3.add(var5);
            }
         }

         for (CompanionVariant var7 : CompanionVariant.values()) {
            if (var7.isAvailable() && hasResources(var7.getId())) {
               var3.add(var7.getId());
            }
         }

         cachedGirls = List.copyOf(var3);
         return cachedGirls;
      }
   }

   public static String categoryOf(String girlId) {
      CompanionVariant var1 = variant(girlId);
      return var1 != null && var1.dlcId() != null ? var1.dlcId() : "original";
   }

   public static void select(int slot, String girlId) {
      if (slot >= 0 && slot < 4 && availableGirls().contains(girlId)) {
         ArrayList var2 = new ArrayList<>(selectedGirls());
         int var3 = var2.indexOf(girlId);
         String var4 = (String)var2.get(slot);
         var2.set(slot, girlId);
         if (var3 >= 0 && var3 != slot) {
            var2.set(var3, var4);
         }

         cI.setTitleGirls(var2);
      }
   }

   public static CompanionVariant variant(String girlId) {
      for (CompanionVariant var4 : CompanionVariant.values()) {
         if (var4.getId().equals(girlId)) {
            return var4;
         }
      }

      return null;
   }

   public static List<qF> categories() {
      ArrayList var0 = new ArrayList();
      var0.add(new qF("original", class_2561.method_43471("bonfie.title.appearance.original"), true));
      addCategory(var0, "scp", "bonfie.dlc.catalog.scp.name");
      addCategory(var0, "furry", "bonfie.dlc.catalog.furry.name");
      addCategory(var0, "security_breach", "bonfie.dlc.catalog.security_breach.name");
      addCategory(var0, "genshin", "bonfie.dlc.catalog.genshin.name");
      addCategory(var0, "in_heat", "bonfie.dlc.catalog.in_heat.name");
      addCategory(var0, "mobs", "bonfie.dlc.catalog.mobs.name");
      addCategory(var0, "sister_location", "bonfie.dlc.catalog.sister_location.name");
      addCategory(var0, "mythic", "bonfie.dlc.catalog.mythic.name");
      String var1 = class_310.method_1551().method_1526().method_4669();
      boolean var2 = var1 != null && var1.toLowerCase(Locale.ROOT).startsWith("en");

      for (sE var4 : DlcManager.packs()) {
         if (!var0.stream().anyMatch(category -> category.id.equals(var4.getId()))) {
            class_5250 var5 = "lucia".equals(var4.getId())
               ? class_2561.method_43471("bonfie.dlc.catalog.lira.name")
               : class_2561.method_43470(var4.displayName(var2));
            var0.add(new qF(var4.getId(), var5, DlcManager.isInstalled(var4.getId())));
         }
      }

      return List.copyOf(var0);
   }

   private qG() {
   }

   private static void addCategory(List<qF> result, String id, String nameKey) {
      result.add(new qF(id, class_2561.method_43471(nameKey), DlcManager.isInstalled(id)));
   }

   public static boolean hasResources(String girlId) {
      if (!"bonfie".equals(girlId) && variant(girlId) == null) {
         return false;
      } else {
         String var1 = GirlStyle.DEFAULT.geoName(girlId);
         String var2 = GirlStyle.DEFAULT.textureName(girlId, 0);
         return GeckoLibCache.getBakedModels()
               .containsKey(
                  new class_2960("bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","geo/",".geo.json">(var1))
               )
            && class_310.method_1551()
               .method_1478()
               .method_14486(
                  new class_2960(
                     "bonfie", StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","textures/entity/",".png">(var2)
                  )
               )
               .isPresent();
      }
   }

   public static void reset() {
      cI.setTitleGirls(DEFAULTS);
   }

   public static List<String> girlsInCategory(String category) {
      return availableGirls().stream().filter(id -> categoryOf(id).equals(category)).toList();
   }

   public static List<String> resolve(List<String> saved, List<String> available) {
      ArrayList var2 = new ArrayList(Collections.nCopies(4, null));
      LinkedHashSet var3 = new LinkedHashSet();

      for (int var4 = 0; var4 < Math.min(4, saved.size()); var4++) {
         String var5 = (String)saved.get(var4);
         if (available.contains(var5) && var3.add(var5)) {
            var2.set(var4, var5);
         }
      }

      ArrayList var8 = new ArrayList<>(DEFAULTS);

      for (String var6 : available) {
         if (!var8.contains(var6)) {
            var8.add(var6);
         }
      }

      for (int var10 = 0; var10 < 4; var10++) {
         if (var2.get(var10) == null) {
            for (String var7 : var8) {
               if (available.contains(var7) && var3.add(var7)) {
                  var2.set(var10, var7);
                  break;
               }
            }

            if (var2.get(var10) == null) {
               var2.set(var10, DEFAULTS.get(var10));
            }
         }
      }

      return List.copyOf(var2);
   }
}
