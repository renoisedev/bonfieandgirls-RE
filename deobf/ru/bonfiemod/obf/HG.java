package ru.bonfiemod.obf;

import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2487;
import net.minecraft.class_2499;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.survival.SurvivalEvent;

public final class HG {
   private static class_2487 pattern(String id, int color) {
      class_2487 var2 = new class_2487();
      var2.method_10582("Pattern", id);
      var2.method_10569("Color", color);
      return var2;
   }

   private static void unlockNovelScenes(class_3222 owner, GirlEntity girl) {
      HM var2 = HN.get(owner.method_5682()).find(owner.method_5667(), girl.girlAssetId());
      if (var2 != null) {
         EG var3 = girl.getRelationship().getNovel();
         if (var2.passedAllUpTo(500) && var3.unlockStoryScene("chronicle")) {
            owner.method_7353(class_2561.method_43471("bonfie.survival.novel.chronicle"), false);
         }

         if (var2.passedAllUpTo(1000) && var3.unlockStoryScene("epilogue")) {
            owner.method_7353(class_2561.method_43471("bonfie.survival.novel.epilogue"), false);
         }
      }
   }

   private static void giveAccessory(class_3222 owner, class_1792 item) {
      class_1799 var2 = new class_1799(item);
      HK.give(owner, var2);
      owner.method_7353(class_2561.method_43469("bonfie.survival.gear.received", new Object[]{var2.method_7964()}), false);
   }

   static void grant(class_3222 owner, GirlEntity girl, SurvivalEvent event) {
      switch (event) {
         case DAY_50:
            e.grant(owner, e.FIRST_MILESTONE);
            break;
         case DAY_100:
            e.grant(owner, e.HUNDRED_DAYS);
            break;
         case DAY_500:
            e.grant(owner, e.HALF_THOUSAND);
            giveAccessory(owner, CH.MEMORY_RING);
            break;
         case DAY_1000:
            e.grant(owner, e.THOUSAND_DAYS);
            e.grant(owner, e.ETERNAL_COMPANION);
            giveAccessory(owner, CH.ETERNAL_AMULET);
            Hz.hint(owner);
            HK.give(owner, memorialBanner());
            HN.get(owner.method_5682()).setWorldFame(owner.method_5667(), true);
            girl.setEternalCompanion(true);
            owner.method_7353(class_2561.method_43469("bonfie.survival.title.granted", new Object[]{girl.method_5476()}), false);
      }

      if (event.isGrand()) {
         HB.begin(owner, girl, event);
      }

      HK.checkFullRuns(owner, girl);
      unlockNovelScenes(owner, girl);
      if (event == SurvivalEvent.DAY_300) {
         girl.getWishes().askSoon();
      }
   }

   private static class_1799 memorialBanner() {
      class_1799 var0 = new class_1799(class_1802.field_8539);
      class_2499 var1 = new class_2499();
      var1.add(pattern("cbo", 15));
      var1.add(pattern("flo", 6));
      var1.add(pattern("bo", 14));
      class_2487 var2 = new class_2487();
      var2.method_10566("Patterns", var1);
      var0.method_7948().method_10566("BlockEntityTag", var2);
      var0.method_7977(class_2561.method_43471("bonfie.survival.banner.name"));
      return var0;
   }

   private HG() {
   }
}
