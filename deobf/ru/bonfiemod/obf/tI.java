package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Arrays;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_2390;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import org.joml.Vector3f;
import ru.bonfiemod.entity.SpecialGift;
import ru.bonfiemod.profile.PlayerAction;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class tI {
   private final GirlEntity girl;
   private int drink;
   private int cue;
   private int active = -1;
   private String style;
   static final String[][] TASTES = new String[][]{
      {"ballora", "green", "forest"},
      {"bonfie", "rosehip", "black"},
      {"celestia", "black", "mint"},
      {"chiku", "black", "green"},
      {"elora", "mint", "rosehip"},
      {"fexa", "forest", "mint"},
      {"ffoxy", "forest", "green"},
      {"ffreddy", "black", "rosehip"},
      {"frenni", "mint", "black"},
      {"goldie", "forest", "rosehip"},
      {"lolbit", "mint", "forest"},
      {"lucia", "green", "black"},
      {"ankha", "rosehip", "forest"},
      {"vilma", "black", "rosehip"},
      {"eliza", "mint", "black"},
      {"enni", "forest", "mint"},
      {"fluttershy", "green", "black"},
      {"rorre", "green", "rosehip"},
      {"tsira", "forest", "black"},
      {"ari", "black", "rosehip"},
      {"siera", "mint", "green"},
      {"tangle", "rosehip", "green"},
      {"malo", "black", "rosehip"},
      {"marie", "green", "mint"},
      {"miko", "green", "forest"},
      {"nile", "rosehip", "green"},
      {"poppi", "rosehip", "mint"},
      {"renamon", "green", "black"},
      {"roxy", "black", "green"},
      {"rubie", "forest", "green"},
      {"sammy", "mint", "black"}
   };
   private final int[] last;
   private static final String CLIP_PREFIX = "tea_";
   static final int[] TOPIC_COUNTS = new int[]{4, 3, 4, 3, 2, 2};
   private int start;
   private UUID player;
   private int cooldownUntil;
   private static final class_2390 STEAM = new class_2390(new Vector3f(0.93F, 0.93F, 0.95F), 0.32F);
   private int taste;
   private static final int COOLDOWN_TICKS = 600;
   private static final String[][] FAMILIES = new String[][]{
      {"green"}, {"black"}, {"mint"}, {"rosehip"}, {"green", "mint"}, {"black", "mint"}, {"green", "rosehip"}, {"black", "rosehip"}, {"forest"}
   };
   private int lookUntil;
   public static final byte HELD_TEA = 20;
   private String id;
   static final String[] TOPICS = new String[]{"take", "sip", "end", "fav", "dislike", "wait"};
   private boolean creative;
   private boolean sipped;

   static void putLengths(Map<String, Integer> lengths) {
      for (int var1 = 0; var1 < ue.GIRLS.length; var1++) {
         lengths.put(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tea_">(ue.GIRLS[var1]), ue.LENGTHS[var1]);
      }
   }

   void onAction(String anim) {
      if (isClip(anim)) {
         if (this.start < 0) {
            this.begin(indexOf(anim.substring("tea_".length())));
         }
      } else {
         this.end();
      }
   }

   private void fire(int kind, int arg, int t, class_1657 giver) {
      switch (kind) {
         case 0:
            this.girl.setHeldVisual((byte)(20 + this.drink));
            break;
         case 1:
            if (isHeld(this.girl.getHeldVisual())) {
               this.girl.setHeldVisual((byte)0);
            }

            this.returnCup(giver);
            break;
         case 2:
            this.girl.method_5783(class_3417.field_18063, 0.5F, 1.3F);
            this.steam(3, 0.01);
         case 3:
         case 4:
         case 18:
         case 21:
         case 22:
         case 23:
         default:
            break;
         case 5:
            this.girl.triggerGiftWowFace(arg);
            break;
         case 6:
            this.girl.triggerBlushFace(arg);
            break;
         case 7:
         case 10:
            this.warmFace(kind, arg);
            break;
         case 8:
            this.girl.triggerThoughtfulFace(arg);
            break;
         case 9:
            this.girl.triggerSurpriseFace(arg);
            break;
         case 11:
            this.girl.triggerFlirtFace(arg);
            break;
         case 12:
            this.girl.triggerWinkFace(arg);
            break;
         case 13:
            this.girl.triggerAngryFace(arg);
            break;
         case 14:
            this.say(giver, 1);
            break;
         case 15:
            if (giver != null) {
               this.girl.method_5988().method_6226(giver, 30.0F, 30.0F);
            }

            this.say(giver, this.taste > 0 ? 3 : (this.taste < 0 ? 4 : 2));
            if (this.drink >= 0) {
               Ku.DRINKS.get(this.drink).applyBenefits(this.girl);
            }

            if (this.taste >= 0) {
               this.girl.spawnHeartParticles();
            }
            break;
         case 16:
            this.lookUntil = t + arg;
            break;
         case 17:
            this.girl.method_5783(class_3417.field_42579, 0.45F, 1.6F);
            break;
         case 19:
            this.girl.triggerKissFace(arg);
            break;
         case 20:
            this.sip(t);
            break;
         case 24:
            this.girl.triggerKissFace(10);
            this.girl.method_5783(class_3417.field_27852, 0.3F, 1.7F);
            this.steam(5, 0.03);
            break;
         case 25:
            this.girl.method_5783(class_3417.field_42579, 0.35F, 1.85F + this.girl.method_6051().method_43057() * 0.1F);
            break;
         case 26:
            this.say(giver, 0);
            break;
         case 27:
            this.girl.extendTalking(10);
            this.girl.triggerGiftWowFace(12);
      }
   }

   static int tasteOf(String girl, int drink) {
      if (drinkx >= 0 && drinkx < FAMILIES.length) {
         for (String[] var5 : TASTES) {
            if (var5[0].equals(girlx)) {
               boolean var6 = false;
               boolean var7 = false;

               for (String var11 : FAMILIES[drinkx]) {
                  var6 |= var11.equals(var5[1]);
                  var7 |= var11.equals(var5[2]);
               }

               return var6 ? 1 : (var7 ? -1 : 0);
            }
         }

         return 0;
      } else {
         return 0;
      }
   }

   private void sip(int t) {
      this.girl.method_5783(class_3417.field_20613, 0.5F, 1.1F + this.girl.method_6051().method_43057() * 0.15F);
      this.girl.extendTalking(4);
      if (!this.sipped) {
         this.sipped = true;
         if (this.taste > 0) {
            this.girl.triggerWarmBlushFace(36);
         } else if (this.taste < 0) {
            if (this.polite()) {
               this.girl.triggerThoughtfulFace(30);
            } else {
               this.girl.triggerAngryFace(14);
            }
         }
      }
   }

   public void end() {
      if (this.active >= 0) {
         if (isHeld(this.girl.getHeldVisual())) {
            this.girl.setHeldVisual((byte)0);
            this.returnCup(this.owner());
         }

         this.active = -1;
         this.start = -1;
      }
   }

   public static int drinkOf(byte held) {
      return isHeld(held) ? held - 20 : -1;
   }

   private void returnCup(class_1657 giver) {
      if (this.drink >= 0 && !this.creative) {
         if (this.player != null || giver != null) {
            class_1799 var2 = new class_1799(Ku.TEA_CUP);
            if (giver != null && giver.method_5858(this.girl) < 576.0 && giver.method_37908() == this.girl.method_37908()) {
               giver.method_31548().method_7398(var2);
            } else {
               this.girl.method_5775(var2);
            }

            this.player = null;
         }
      }
   }

   public static int colorOf(int drink) {
      return Ku.DRINKS.get(drinkx).color;
   }

   private void warmFace(int kind, int arg) {
      if (this.taste < 0 && this.sipped) {
         this.girl.triggerThoughtfulFace(arg);
      } else {
         if (kind != 7 && this.taste <= 0) {
            this.girl.triggerPetFace(arg);
         } else {
            this.girl.triggerWarmBlushFace(arg);
         }
      }
   }

   private static int indexOf(String girl) {
      for (int var1 = 0; var1 < ue.GIRLS.length; var1++) {
         if (ue.GIRLS[var1].equals(girlx)) {
            return var1;
         }
      }

      return -1;
   }

   tI(GirlEntity girl) {
      this.drink = -1;
      this.start = -1;
      this.last = new int[TOPICS.length];
      this.girl = girlx;
      Arrays.fill(this.last, -1);
   }

   public boolean isPlaying() {
      return this.active >= 0;
   }

   private void begin(int idx) {
      this.active = idx;
      this.id = ue.GIRLS[idx];
      this.style = ue.STYLES[idx];
      this.start = this.girl.field_6012;
      this.cue = 0;
      this.lookUntil = 0;
      this.sipped = false;
      this.drink = 0;
      this.taste = 0;
      this.player = null;
   }

   private void say(class_1657 giver, int topic) {
      if (giver != null && !(giver.method_5858(this.girl) > 576.0) && giver.method_37908() == this.girl.method_37908()) {
         this.girl.sayTo(giver, this.line(this.id, topic));
      }
   }

   public void offer(class_1657 giver, class_1799 stack, Kn item) {
      String var4 = this.girl.girlAssetId();
      int var5 = indexOf(var4);
      if (this.girl.field_6012 < this.cooldownUntil) {
         if (var5 >= 0) {
            this.girl.sayTo(giver, this.line(var4, 5));
         }
      } else {
         this.cooldownUntil = this.girl.field_6012 + 600;
         int var6 = Ku.DRINKS.indexOf(item);
         int var7 = tasteOf(var4, var6);
         this.creative = giver.method_31549().field_7477;
         if (!this.creative) {
            stack.method_7934(1);
         }

         Ed.onAffectionateInteraction(this.girl, this.girl.specialGiftAffection(SpecialGift.TRINKET), var7 > 0 ? 20.0F : (var7 < 0 ? 6.0F : 13.0F));
         Fo.recordFor(this.girl, giver, PlayerAction.GIFT);
         if (giver instanceof class_3222 var8) {
            b.teaServed(var8, var7 > 0);
         }

         if (var5 >= 0 && var6 >= 0) {
            this.girl.requestActionForced(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tea_">(var4));
            if (this.active == var5 && this.start == this.girl.field_6012) {
               this.drink = var6;
               this.taste = var7;
               this.player = giver.method_5667();
               this.girl.method_5988().method_6226(giver, 30.0F, 30.0F);
               return;
            }
         }

         this.girl.requestAction("drink");
         item.applyBenefits(this.girl);
         this.drink = var6;
         if (var7 > 0) {
            this.girl.triggerWarmBlushFace(60);
         } else if (var7 < 0) {
            this.girl.triggerThoughtfulFace(40);
         } else {
            this.girl.triggerPetFace(40);
         }

         if (var5 >= 0) {
            this.girl.sayTo(giver, this.line(var4, var7 > 0 ? 3 : (var7 < 0 ? 4 : 2)));
         }

         this.returnCup(giver);
      }
   }

   static String key(String girl, String topic, int n) {
      return girlx + topic + n;
   }

   static boolean isClip(String anim) {
      return anim != null && anim.startsWith("tea_") && indexOf(anim.substring("tea_".length())) >= 0;
   }

   private void steam(int count, double speed) {
      if (this.girl.method_37908() instanceof class_3218 var4) {
         double var15 = Math.toRadians(this.girl.field_6283);
         double var7 = -Math.sin(var15);
         double var9 = Math.cos(var15);
         int var11 = count * 2;

         for (int var12 = 0; var12 < var11; var12++) {
            double var13 = 0.06 + 0.22 * var12 / Math.max(1, var11 - 1);
            var4.method_14199(
               STEAM,
               this.girl.method_23317() + var7 * 0.36,
               this.girl.method_23320() - 0.42 + var13,
               this.girl.method_23321() + var9 * 0.36,
               1,
               0.025,
               0.015,
               0.025,
               speed * 0.5
            );
         }
      }
   }

   private class_1657 owner() {
      return this.player == null ? null : this.girl.method_37908().method_18470(this.player);
   }

   void tick() {
      if (this.active >= 0) {
         int var1 = this.girl.field_6012 - this.start;
         class_1657 var2 = this.owner();

         for (int[] var3 = ue.CUES[this.active]; this.cue * 3 < var3.length && var3[this.cue * 3] <= var1; this.cue++) {
            this.fire(var3[this.cue * 3 + 1], var3[this.cue * 3 + 2], var1, var2);
         }

         if (var1 < this.lookUntil && var2 != null) {
            this.girl.method_5988().method_6226(var2, 30.0F, 30.0F);
         }

         if (!this.sipped && isHeld(this.girl.getHeldVisual()) && var1 % 9 == 0) {
            this.steam(1, 0.004);
         }

         if (var1 >= ue.LENGTHS[this.active]) {
            this.end();
         }
      }
   }

   private String line(String g, int topic) {
      int var3 = TOPIC_COUNTS[topic];
      int var4 = 0;
      if (var3 > 1) {
         do {
            var4 = this.girl.method_6051().method_43048(var3);
         } while (var4 == this.last[topic]);
      }

      this.last[topic] = var4;
      return key(g, TOPICS[topic], var4 + 1);
   }

   private boolean polite() {
      return "saucer".equals(this.style) || "cozy".equals(this.style);
   }

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> controller) {
      for (String var4 : ue.GIRLS) {
         controller.triggerableAnim(
            StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","tea_">(var4),
            RawAnimation.begin().thenPlay(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","animation.bonfie.tea_">(var4))
         );
      }

      return controller;
   }

   public static boolean isHeld(byte held) {
      return held >= 20 && held < 20 + Ku.DRINKS.size();
   }
}
