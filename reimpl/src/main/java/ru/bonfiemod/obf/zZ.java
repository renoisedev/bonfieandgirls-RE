package ru.bonfiemod.obf;

import java.util.Map;
import java.util.WeakHashMap;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import ru.bonfiemod.entity.interaction.DirectTouchPart;
import net.minecraft.class_1297;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.Ht;
import ru.bonfiemod.obf.sV;

public final class zZ {
   public static final int KISS_LINES = 3;
   static final Map<GirlEntity, Integer> NEXT_REACTION = new WeakHashMap<>();
   static final Map<GirlEntity, Integer> NEXT_KISS = new WeakHashMap<>();
   public static final int SQUEEZE_LINES = 4;
   static final int COOLDOWN = 24;
   static final Map<GirlEntity, Integer> NEXT_LINE = new WeakHashMap<>();
   public static final int REACT_LINES = 6;
   static final int LINE_COOLDOWN = 140;
   static final int KISS_COOLDOWN = 40;

   zZ() {
   }

   static boolean mayTalk(GirlEntity girl) {
      if (girl.field_6012 < NEXT_LINE.getOrDefault(girl, 0)) {
         return false;
      } else {
         NEXT_LINE.put(girl, girl.field_6012 + 140);
         return true;
      }
   }

   public static void react(class_3222 class_32222, GirlEntity girlEntity, DirectTouchPart directTouchPart, boolean bl) {
        if (directTouchPart == null || !girlEntity.method_5805() || !girlEntity.method_6171((class_1309)class_32222) || girlEntity.method_5858((class_1297)class_32222) > 25.0 || !girlEntity.isMenuFocused()) {
            return;
        }
        Ht.touch(girlEntity, directTouchPart, bl);
        int n = NEXT_REACTION.getOrDefault((Object)girlEntity, 0);
        if (girlEntity.field_6012 < n) {
            return;
        }
        NEXT_REACTION.put(girlEntity, girlEntity.field_6012 + 24);
        zZ.applyEmotion(girlEntity, directTouchPart);
        girlEntity.markInteraction();
        sV.recordPhysicalContact(class_32222, girlEntity, false);
        girlEntity.addTouchBlush();
        if (!zZ.mayTalk(girlEntity)) {
            return;
        }
        String[] stringArray = girlEntity.ownTouchLines(directTouchPart, bl);
        if (stringArray != null && stringArray.length > 0) {
            girlEntity.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43471((String)stringArray[girlEntity.method_6051().method_43048(stringArray.length)]));
            return;
        }
        String string = bl ? "squeeze" : "react";
        int n2 = bl ? 4 : 6;
        String callSite = ("bonfie.touch." + ((String)string) + "." + (girlEntity.girlAssetId()) + "." + (girlEntity.method_6051().method_43048(n2) + 1));
        girlEntity.sayTo((class_1657)class_32222, (class_2561)class_2561.method_48322((String)((Object)callSite), (String)"\u0414\u0430\u0432\u0430\u0439 \u0447\u0443\u0442\u044c \u043e\u0441\u0442\u043e\u0440\u043e\u0436\u043d\u0435\u0435.", (Object[])new Object[]{class_2561.method_43471((String)directTouchPart.dativeTranslationKey())}));
    }

   static void applyEmotion(GirlEntity girl, DirectTouchPart part) {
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

   public static void kiss(class_3222 class_32222, GirlEntity girlEntity, DirectTouchPart directTouchPart) {
        if (directTouchPart == null || !girlEntity.method_5805() || !girlEntity.method_6171((class_1309)class_32222) || girlEntity.method_5858((class_1297)class_32222) > 9.0 || !girlEntity.isMenuFocused()) {
            return;
        }
        girlEntity.method_37908().method_43128(null, girlEntity.method_23317(), girlEntity.method_23323(0.5), girlEntity.method_23321(), Hn.TOUCH_KISS, class_3419.field_15254, 0.85f, 0.95f + girlEntity.method_6051().method_43057() * 0.1f);
        int n = NEXT_KISS.getOrDefault((Object)girlEntity, 0);
        if (girlEntity.field_6012 < n) {
            return;
        }
        NEXT_KISS.put(girlEntity, girlEntity.field_6012 + 40);
        girlEntity.triggerFlirtFace(60);
        girlEntity.addTouchBlush();
        girlEntity.addTouchBlush();
        girlEntity.markInteraction();
        sV.recordPhysicalContact(class_32222, girlEntity, false);
        if (!zZ.mayTalk(girlEntity)) {
            return;
        }
        String callSite = ("bonfie.touch.kiss." + ((String)directTouchPart.kissGroup()) + "." + (girlEntity.girlAssetId()) + "." + (girlEntity.method_6051().method_43048(3) + 1));
        girlEntity.sayTo((class_1657)class_32222, (class_2561)class_2561.method_48321((String)((Object)callSite), (String)"\u041e\u0439\u2026"));
    }

   public static void react(class_3222 player, GirlEntity girl, DirectTouchPart part) {
      react(player, girl, part, false);
   }
}
