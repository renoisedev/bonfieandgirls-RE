package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import ru.bonfiemod.entity.interaction.DirectTouchPart;

public final class zZ {
   public static final int KISS_LINES = 3;
   private static final Map<GirlEntity, Integer> NEXT_REACTION = new WeakHashMap<>();
   private static final Map<GirlEntity, Integer> NEXT_KISS = new WeakHashMap<>();
   public static final int SQUEEZE_LINES = 4;
   private static final int COOLDOWN = 24;
   private static final Map<GirlEntity, Integer> NEXT_LINE = new WeakHashMap<>();
   public static final int REACT_LINES = 6;
   private static final int LINE_COOLDOWN = 140;
   private static final int KISS_COOLDOWN = 40;

   private zZ() {
   }

   private static boolean mayTalk(GirlEntity girl) {
      if (girl.field_6012 < NEXT_LINE.getOrDefault(girl, 0)) {
         return false;
      } else {
         NEXT_LINE.put(girl, girl.field_6012 + 140);
         return true;
      }
   }

   public static void react(class_3222 player, GirlEntity girl, DirectTouchPart part, boolean squeezed) {
      if (part != null && girl.method_5805() && girl.method_6171(player) && !(girl.method_5858(player) > 25.0) && girl.isMenuFocused()) {
         Ht.touch(girl, part, squeezed);
         int var4 = NEXT_REACTION.getOrDefault(girl, 0);
         if (girl.field_6012 >= var4) {
            NEXT_REACTION.put(girl, girl.field_6012 + 24);
            applyEmotion(girl, part);
            girl.markInteraction();
            sV.recordPhysicalContact(player, girl, false);
            girl.addTouchBlush();
            if (mayTalk(girl)) {
               String[] var5 = girl.ownTouchLines(part, squeezed);
               if (var5 != null && var5.length > 0) {
                  girl.sayTo(player, class_2561.method_43471(var5[girl.method_6051().method_43048(var5.length)]));
               } else {
                  String var6 = squeezed ? "squeeze" : "react";
                  int var7 = squeezed ? 4 : 6;
                  String var8 = var6 + girl.girlAssetId() + (girl.method_6051().method_43048(var7) + 1);
                  girl.sayTo(
                     player, class_2561.method_48322(var8, "Давай чуть осторожнее.", new Object[]{class_2561.method_43471(part.dativeTranslationKey())})
                  );
               }
            }
         }
      }
   }

   private static void applyEmotion(GirlEntity girl, DirectTouchPart part) {
      boolean var2 = girl.method_6051().method_43057() < 0.28F;
      switch (part.zone()) {
         case FACE:
            if (var2) {
               girl.triggerPetFace(55);
            } else {
               girl.triggerDynamicSmile();
            }
            break;
         case HAND:
            if (var2) {
               girl.triggerPetFace(36);
            } else {
               girl.triggerDynamicSmile();
            }
            break;
         case CHEST:
            girl.triggerSurpriseFace(34);
            break;
         case ARM:
            girl.triggerSurpriseFace(26);
            break;
         case BODY:
            if (var2) {
               girl.triggerPetFace(30);
            } else {
               girl.triggerDynamicSmile();
            }
            break;
         case LEG:
            girl.triggerSurpriseFace(28);
            break;
         case HIPS:
            girl.triggerSurpriseFace(40);
            break;
         case FOOT:
            girl.triggerSurpriseFace(32);
      }

      String var3 = girl.girlAssetId();
      switch (var3) {
         case "chiku":
            girl.triggerGiftWowFace(42);
            break;
         case "fexa":
            girl.triggerFlirtFace(48);
            break;
         case "frenni":
            if (var2) {
               girl.triggerPetFace(62);
            } else {
               girl.triggerDynamicSmile();
            }
            break;
         case "marie":
            girl.triggerWinkFace(34);
            break;
         case "elora":
            girl.triggerFlirtFace(70);
            girl.triggerWinkFace(36);
            break;
         case "lucia":
            girl.triggerSurpriseFace(38);
            break;
         case "rubie":
            girl.triggerSurpriseFace(46);
            break;
         case "goldie":
            girl.triggerThoughtfulFace(48);
            break;
         case "malo":
            girl.triggerSurpriseFace(40);
            break;
         case "renamon":
            girl.triggerThoughtfulFace(36);
            break;
         case "roxy":
            girl.triggerWinkFace(34);
            break;
         case "miko":
            girl.triggerWinkFace(30);
            break;
         case "nile":
            girl.triggerPetFace(44);
            break;
         default:
            if (var2) {
               girl.triggerPetFace(54);
            } else {
               girl.triggerDynamicSmile();
            }
      }
   }

   public static void kiss(class_3222 player, GirlEntity girl, DirectTouchPart part) {
      if (part != null && girl.method_5805() && girl.method_6171(player) && !(girl.method_5858(player) > 9.0) && girl.isMenuFocused()) {
         girl.method_37908()
            .method_43128(
               null,
               girl.method_23317(),
               girl.method_23323(0.5),
               girl.method_23321(),
               Hn.TOUCH_KISS,
               class_3419.field_15254,
               0.85F,
               0.95F + girl.method_6051().method_43057() * 0.1F
            );
         int var3 = NEXT_KISS.getOrDefault(girl, 0);
         if (girl.field_6012 >= var3) {
            NEXT_KISS.put(girl, girl.field_6012 + 40);
            girl.triggerFlirtFace(60);
            girl.addTouchBlush();
            girl.addTouchBlush();
            girl.markInteraction();
            sV.recordPhysicalContact(player, girl, false);
            if (mayTalk(girl)) {
               String var4 = part.kissGroup() + girl.girlAssetId() + (girl.method_6051().method_43048(3) + 1);
               girl.sayTo(player, class_2561.method_48321(var4, "Ой…"));
            }
         }
      }
   }

   public static void react(class_3222 player, GirlEntity girl, DirectTouchPart part) {
      react(player, girl, part, false);
   }
}
