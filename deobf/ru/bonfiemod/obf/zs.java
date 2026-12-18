package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import net.minecraft.class_5819;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationController.State;
import software.bernie.geckolib.core.animation.AnimationProcessor.QueuedAnimation;

public final class zs {
   private static final String[] IDLE = new String[]{"peek", "cheeks", "brow", "cascade", "peek", "brow", "full"};
   public static final String UNPIN = "unpin";
   private static final Map<UUID, Long> NEXT_HURT = new HashMap<>();
   public static final String PIN_SUFFIX = "_pin";
   private static final Map<UUID, Long> BUSY_UNTIL = new HashMap<>();
   private static final Map<UUID, Long> NEXT_IDLE = new HashMap<>();
   public static final String CONTROLLER = "sister_face";
   public static final String CLIP_PREFIX = "animation.sister_face.";

   public static void unpin(xY girl) {
      String var1 = girl.pinnedFaceAct();
      if (!var1.isEmpty()) {
         girl.setPinnedFaceAct("");
         if (zt.hasPinPeak(var1)) {
            girl.triggerAnim("sister_face", girl.girlAssetId() + var1);
         }

         BUSY_UNTIL.put(girl.method_5667(), girl.method_37908().method_8510() + 40L);
      }
   }

   public static boolean play(xY girl, String act) {
      int var2 = zt.lengthTicks(girl.girlAssetId(), act);
      if (var2 >= 0 && has(girl)) {
         girl.triggerAnim("sister_face", girl.girlAssetId() + act);
         BUSY_UNTIL.put(girl.method_5667(), girl.method_37908().method_8510() + var2);
         return true;
      } else {
         return false;
      }
   }

   private static String busyKey(xY girl) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","bonfie.",".face.busy">(girl.girlAssetId());
   }

   public static void toggleHold(xY girl) {
      if (has(girl)) {
         boolean var1 = !girl.isFaceHeldOpen();
         girl.setPinnedFaceAct("");
         girl.setFaceHeldOpen(var1);
         girl.triggerAnim("sister_face", girl.girlAssetId() + (var1 ? "open" : "close"));
         Ht.play(girl, Hp.SERVO);
         BUSY_UNTIL.put(girl.method_5667(), girl.method_37908().method_8510() + 30L);
      }
   }

   private static String playing(GirlEntity girl) {
      try {
         AnimationController var1 = (AnimationController)girl.getAnimatableInstanceCache()
            .getManagerForId(girl.method_5628())
            .getAnimationControllers()
            .get("sister_face");
         if (var1 != null && var1.isPlayingTriggeredAnimation()) {
            QueuedAnimation var2 = var1.getCurrentAnimation();
            return var2 != null && var1.getAnimationState() != State.STOPPED ? var2.animation().name().toLowerCase(Locale.ROOT) : null;
         } else {
            return null;
         }
      } catch (RuntimeException var3) {
         return null;
      }
   }

   public static void pin(xY girl, String act) {
      if (has(girl) && zt.lengthTicks(girl.girlAssetId(), act) >= 0) {
         girl.setFaceHeldOpen(false);
         girl.setPinnedFaceAct(act);
         if (zt.hasPinPeak(act)) {
            girl.triggerAnim("sister_face", girl.girlAssetId() + act);
         }

         BUSY_UNTIL.put(girl.method_5667(), girl.method_37908().method_8510() + 30L);
      }
   }

   private static boolean calm(xY girl) {
      return girl.method_5805() && !zr.busy(girl) && !girl.method_6510() && girl.method_5968() == null && !girl.isWorkBusy();
   }

   static void tick(xY girl, long now) {
      if (has(girl) && calm(girl) && !girl.isFaceHeldOpen() && girl.pinnedFaceAct().isEmpty()) {
         long var3 = girl.method_37908().method_8510();
         if (var3 >= BUSY_UNTIL.getOrDefault(girl.method_5667(), 0L)) {
            class_5819 var5 = girl.method_6051();
            long var6 = NEXT_IDLE.computeIfAbsent(girl.method_5667(), k -> var3 + 400L + var5.method_43048(800));
            if (var3 >= var6) {
               String[] var8 = zt.actsOf(girl.girlAssetId());
               play(
                  girl,
                  var8.length > zt.ACTS.length && var5.method_43048(4) == 0
                     ? var8[zt.ACTS.length + var5.method_43048(var8.length - zt.ACTS.length)]
                     : IDLE[var5.method_43048(IDLE.length)]
               );
               NEXT_IDLE.put(girl.method_5667(), var3 + 700L + var5.method_43048(800));
            }
         }
      }
   }

   static void onHurt(xY girl) {
      if (has(girl) && !girl.isPoweredOff() && !girl.method_6113() && !girl.isFaceHeldOpen() && girl.pinnedFaceAct().isEmpty()) {
         long var1 = girl.method_37908().method_8510();
         if (var1 >= NEXT_HURT.getOrDefault(girl.method_5667(), 0L)) {
            NEXT_HURT.put(girl.method_5667(), var1 + 160L);
            play(girl, "rattle");
         }
      }
   }

   public static boolean faceOpen(GirlEntity girl) {
      if (!has(girl)) {
         return false;
      } else if (!(girl instanceof xY var1 && (var1.isFaceHeldOpen() || !var1.pinnedFaceAct().isEmpty()))) {
         String var2 = playing(girl);
         return var2 != null && var2.startsWith("animation.sister_face.");
      } else {
         return true;
      }
   }

   public static boolean has(GirlEntity girl) {
      String var1 = girl.girlAssetId();

      for (String var5 : zt.GIRLS) {
         if (var5.equals(var1)) {
            return true;
         }
      }

      return false;
   }

   static void request(xY girl, class_3222 owner, String action) {
      String var3 = action.substring(action.indexOf("_face_") + "_face_".length());
      if ("hold".equals(var3)) {
         toggleHold(girl);
      } else if ("unpin".equals(var3)) {
         unpin(girl);
      } else if (var3.endsWith("_pin")) {
         pin(girl, var3.substring(0, var3.length() - "_pin".length()));
         NEXT_IDLE.put(girl.method_5667(), girl.method_37908().method_8510() + 600L);
      } else {
         if (!girl.pinnedFaceAct().isEmpty()) {
            girl.setPinnedFaceAct("");
         }

         if (!girl.isFaceHeldOpen()) {
            if (zr.busy(girl)) {
               girl.sayTo(owner, class_2561.method_43471(busyKey(girl)));
            } else {
               play(girl, var3);
               NEXT_IDLE.put(girl.method_5667(), girl.method_37908().method_8510() + 600L);
            }
         }
      }
   }

   private static boolean covers(String act) {
      if (act.isEmpty()) {
         return false;
      } else {
         for (String var4 : zt.COVERS_MOUTH) {
            if (var4.equals(act)) {
               return true;
            }
         }

         return false;
      }
   }

   private zs() {
   }

   public static boolean coversMouth(GirlEntity girl) {
      if (!has(girl)) {
         return false;
      } else if (girl instanceof xY var1 && var1.isFaceHeldOpen()) {
         return true;
      } else if (girl instanceof xY var6 && covers(var6.pinnedFaceAct())) {
         return true;
      } else {
         String var7 = playing(girl);
         if (var7 != null && var7.startsWith("animation.sister_face.")) {
            if (var7.endsWith("_in")) {
               var7 = var7.substring(0, var7.length() - 3);
            } else if (var7.endsWith("_out")) {
               var7 = var7.substring(0, var7.length() - 4);
            }

            for (String var5 : zt.COVERS_MOUTH) {
               if (var7.endsWith(StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","_">(var5))) {
                  return true;
               }
            }

            return false;
         } else {
            return false;
         }
      }
   }
}
