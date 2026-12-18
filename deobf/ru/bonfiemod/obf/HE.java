package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.survival.SurvivalEvent;

public final class HE {
   public static final int LEAD_DAYS = 10;
   public static final float REWARD_BONUS = 1.5F;

   public static boolean offerFromInventory(class_3222 owner, GirlEntity girl) {
      HN var2 = HN.get(owner.method_5682());
      HM var3 = var2.find(owner.method_5667(), girl.girlAssetId());
      if (var3 != null && var3.getQuestDay() != 0 && !var3.isQuestDone()) {
         class_1792 var4 = itemFor(var3.getQuestDay());
         if (var4 == null) {
            return false;
         } else {
            for (int var5 = 0; var5 < owner.method_31548().method_5439(); var5++) {
               class_1799 var6 = owner.method_31548().method_5438(var5);
               if (var6.method_31574(var4)) {
                  return offerItem(owner, girl, var6);
               }
            }

            return false;
         }
      } else {
         return false;
      }
   }

   static void checkOffer(class_3222 owner, GirlEntity girl, int day) {
      SurvivalEvent var3 = SurvivalEvent.after(day);
      if (var3 != null && var3.hasQuest() && var3.day() - day <= 10) {
         class_1792 var4 = itemFor(var3.day());
         if (var4 != null) {
            HN var5 = HN.get(owner.method_5682());
            if (var5.openQuest(owner.method_5667(), girl.girlAssetId(), var3.day())) {
               String var6 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.survival.quest.ask.">(
                  girl.girlAssetId()
               );
               girl.sayTo(
                  owner, class_2561.method_43469(var6, new Object[]{class_2561.method_43471(var4.method_7876()), var3.day()}), SpeechPriority.REACTION, null
               );
            }
         }
      }
   }

   private HE() {
   }

   static float rewardMultiplier(class_3222 owner, GirlEntity girl, SurvivalEvent event) {
      HN var3 = HN.get(owner.method_5682());
      HM var4 = var3.find(owner.method_5667(), girl.girlAssetId());
      if (var4 != null && var4.getQuestDay() == event.day()) {
         boolean var5 = var4.isQuestDone();
         var3.closeQuest(owner.method_5667(), girl.girlAssetId());
         if (!var5) {
            return 1.0F;
         } else {
            owner.method_7353(class_2561.method_43471("bonfie.survival.quest.rewarded"), false);
            HK.give(owner, new class_1799(class_1802.field_8477, event.day() >= 500 ? 8 : 3));
            HK.give(owner, new class_1799(class_1802.field_8463, event.day() >= 1000 ? 4 : 1));
            return 1.5F;
         }
      } else {
         return 1.0F;
      }
   }

   public static class_1792 itemFor(int milestoneDay) {
      return switch (milestoneDay) {
         case 100 -> class_1802.field_17514;
         case 500 -> class_1802.field_8207;
         case 1000 -> class_1802.field_38746;
         default -> null;
      };
   }

   public static int pendingFor(HM pair) {
      return pair != null && !pair.isQuestDone() ? pair.getQuestDay() : 0;
   }

   public static boolean offerItem(class_3222 owner, GirlEntity girl, class_1799 stack) {
      if (stack.method_7960()) {
         return false;
      } else {
         HN var3 = HN.get(owner.method_5682());
         HM var4 = var3.find(owner.method_5667(), girl.girlAssetId());
         if (var4 != null && var4.getQuestDay() != 0 && !var4.isQuestDone()) {
            class_1792 var5 = itemFor(var4.getQuestDay());
            if (var5 != null && stack.method_31574(var5)) {
               if (!var3.completeQuest(owner.method_5667(), girl.girlAssetId())) {
                  return false;
               } else {
                  stack.method_7934(1);
                  String var6 = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","bonfie.survival.quest.thanks.">(
                     girl.girlAssetId()
                  );
                  girl.sayTo(owner, var6);
                  girl.triggerGiftWowFace(140);
                  girl.requestAction("gift_wow");
                  Ed.onStoryInteraction(girl, 2.0F, 8.0F);
                  return true;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      }
   }
}
