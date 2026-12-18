package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3414;
import net.minecraft.class_3417;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import net.minecraft.class_1937;
import net.minecraft.class_2394;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Hn;
import ru.bonfiemod.obf.Ht;
import ru.bonfiemod.obf.tB;

public final class tA {
   static final String RIG_VARIANT = "__";
   int cue;
   static final float[] VOLUME = new float[]{0.55F, 0.6F, 0.5F, 0.35F, 0.6F, 0.25F, 0.5F, 0.45F, 0.5F, 0.25F, 0.3F, 0.7F};
   static final int SOUND_GIGGLE = 11;
   int active = -1;
   static final float[] PITCH = new float[]{1.1F, 0.9F, 1.2F, 1.9F, 1.2F, 1.5F, 1.0F, 1.2F, 1.3F, 1.6F, 1.9F, 1.0F};
   final GirlEntity girl;
   static final class_3414[] SOUNDS = new class_3414[]{
      Hn.PATTY_CLAP,
      class_3417.field_15053,
      class_3417.field_14808,
      class_3417.field_24062,
      class_3417.field_18063,
      class_3417.field_14706,
      class_3417.field_14573,
      class_3417.field_14628,
      class_3417.field_14581,
      class_3417.field_16865,
      class_3417.field_15197,
      Hn.GIGGLE
   };
   int start;
   public static final String COMMON = "*";

   static boolean isRigVariant(String anim) {
      return anim.contains("__");
   }

   void fire(int kind, int arg) {
      switch (kind) {
         case 0:
            this.girl.triggerDynamicSmile();
            break;
         case 1:
            this.girl.triggerGiftWowFace(arg);
            break;
         case 2:
            this.girl.triggerBlushFace(arg);
            break;
         case 3:
            this.girl.triggerWarmBlushFace(arg);
            break;
         case 4:
            this.girl.triggerThoughtfulFace(arg);
            break;
         case 5:
            this.girl.triggerSurpriseFace(arg);
            break;
         case 6:
            this.girl.triggerPetFace(arg);
            break;
         case 7:
            this.girl.triggerFlirtFace(arg);
            break;
         case 8:
            this.girl.triggerWinkFace(arg);
            break;
         case 9:
            this.girl.triggerKissFace(arg);
            break;
         case 10:
            this.girl.triggerAngryFace(arg);
            break;
         case 11:
            this.girl.triggerSadFace(arg);
            break;
         case 12:
            this.sound(arg);
            break;
         case 13:
            if (this.girl.method_37908() instanceof class_3218 var3) {
               double var6 = Math.toRadians(this.girl.field_6283);
               var3.method_14199(
                  class_2398.field_11201,
                  this.girl.method_23317() - Math.sin(var6) * 0.6,
                  this.girl.method_23318() + this.girl.method_17682() * 0.62,
                  this.girl.method_23321() + Math.cos(var6) * 0.6,
                  1,
                  0.02,
                  0.02,
                  0.02,
                  0.0
               );
            }
            break;
         case 14:
            this.girl.triggerCryFace(arg);
            break;
         case 15:
            this.girl.triggerSquintFace(arg);
            break;
         case 16:
            this.girl.triggerEyeRollFace(arg);
            break;
         case 17:
            this.girl.triggerSlyFace(arg);
      }
   }

   public static String rigVariant(String string, String string2) {
        String callSite = (((String)string2) + (RIG_VARIANT) + (string));
        for (String[] stringArray : tB.PERSONAL) {
            if (!stringArray[0].equals(callSite)) continue;
            return callSite;
        }
        return string2;
    }

   void tick() {
      Ht.tickRequest(this.girl);
      if (this.active >= 0) {
         int[] var1 = tB.CUES[this.active];

         for (int var2 = this.girl.field_6012 - this.start; this.cue * 3 < var1.length && var1[this.cue * 3] <= var2; this.cue++) {
            this.fire(var1[this.cue * 3 + 1], var1[this.cue * 3 + 2]);
         }

         if (this.cue * 3 >= var1.length) {
            this.active = -1;
         }
      }
   }

   void onAction(String anim) {
      Ht.onAction(this.girl, anim);
      this.active = indexOf(anim);
      this.start = this.girl.field_6012;
      this.cue = 0;
   }

   static void putLengths(Map<String, Integer> lengths) {
      for (int var1 = 0; var1 < tB.PERSONAL.length; var1++) {
         lengths.put(tB.PERSONAL[var1][0], tB.PERSONAL_TICKS[var1]);
      }
   }

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> controller) {
      for (String[] var4 : tB.PERSONAL) {
         controller.triggerableAnim(var4[0], RawAnimation.begin().thenPlay(var4[1]));
      }

      return controller;
   }

   static int indexOf(String anim) {
      for (int var1 = 0; var1 < tB.NAMES.length; var1++) {
         if (tB.NAMES[var1].equals(anim)) {
            return var1;
         }
      }

      return -1;
   }

   public static String[] girlsWithGestures() {
      LinkedHashSet<java.lang.String> var0 = new LinkedHashSet();

      for (String[] var4 : tB.PERSONAL) {
         if (!"*".equals(var4[2]) && !isRigVariant(var4[0])) {
            var0.add(var4[2]);
         }
      }

      return var0.toArray(new String[0]);
   }

   public static String[] personal(String girl) {
      ArrayList<java.lang.String> var1 = new ArrayList();

      for (String[] var5 : tB.PERSONAL) {
         if (var5[2].equals(girl) && !isRigVariant(var5[0])) {
            var1.add(var5[0]);
         }
      }

      return var1.toArray(new String[0]);
   }

   tA(GirlEntity girl) {
      this.girl = girl;
   }

   void sound(int i) {
      if (i >= 0 && i < SOUNDS.length) {
         if (i != 11 || "bonfie".equals(this.girl.girlAssetId())) {
            this.girl.method_5783(SOUNDS[i], VOLUME[i], PITCH[i] + (this.girl.method_6051().method_43057() - 0.5F) * 0.1F);
         }
      }
   }
}
