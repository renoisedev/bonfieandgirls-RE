package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;

public enum GQ {
   FEET("feet"),
   HAND("hand"),
   LAP("lap"),
   SIDE_KISS("side_kiss"),
   CARRY("carry"),
   SQUISH("squish"),
   BACK_HUG("back_hug"),
   SIT("sit"),
   HOT("hot"),
   THIGHS("thighs");
   public final String id;
   // $VF: synthetic field
   private static final GQ[] $VALUES = $values();
   public final String title;
   public final String description;

   public boolean unlocked(GirlEntity girl) {
      if (!this.available(girl)) {
         return false;
      } else if (this != HOT) {
         return true;
      } else {
         for (int var2 = 1; var2 <= girl.sceneCount(); var2++) {
            if (girl.sceneUnlocked(var2)) {
               return true;
            }
         }

         return false;
      }
   }

   public int affectionNeeded(GirlEntity girl) {
      int var2 = Integer.MAX_VALUE;

      for (int var3 = 1; var3 <= girl.sceneCount(); var3++) {
         var2 = Math.min(var2, girl.sceneAffectionNeeded(var3));
      }

      return var2 == Integer.MAX_VALUE ? 0 : var2;
   }

   public boolean available(GirlEntity girl) {
      if (girl != null) {
         switch (this) {
            case FEET:
               if (Gg.available(girl, Ge.FEET)) {
                  return true;
               }
               break;
            case SIDE_KISS:
               if (Gg.available(girl, Ge.SIDE_KISS)) {
                  return true;
               }
               break;
            case BACK_HUG:
               if (Gg.available(girl, Ge.BACK_HUG)) {
                  return true;
               }
               break;
            case SQUISH:
               if (girl.isBaseBonfie()) {
                  return true;
               }
               break;
            case HOT:
               if (girl.sceneCount() > 0) {
                  return true;
               }
               break;
            default:
               return true;
         }
      }

      return false;
   }

   public static GQ byId(String id) {
      for (GQ var4 : values()) {
         if (var4.id.equals(idx)) {
            return var4;
         }
      }

      return null;
   }

   public static List<GQ> forGirl(GirlEntity girl) {
      ArrayList var1 = new ArrayList();

      for (GQ var5 : values()) {
         if (var5.available(girl)) {
            var1.add(var5);
         }
      }

      return List.copyOf(var1);
   }

   private GQ(String var3) {
      this.id = var3;
      this.title = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.romantic.activity.",".title">(var3);
      this.description = StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.romantic.activity.",".description">(
         var3
      );
   }
}
