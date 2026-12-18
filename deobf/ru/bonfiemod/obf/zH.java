package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1294;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1661;
import net.minecraft.class_1792;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2246;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_5134;
import ru.bonfiemod.mood.MoodReason;

public final class zH {
   private static final int STARE_LINE_COOLDOWN = 4800;
   static final int STITCH_COOLDOWN = 3600;
   static final double UNTANGLE_RADIUS = 6.0;
   public static final float STITCH_HEAL = 6.0F;
   public static final float WORK_FACTOR = 1.18F;
   private static final Map<UUID, Integer> STARE = new HashMap<>();
   private static final Map<UUID, Integer> HITS = new HashMap<>();
   private static final double STATIC_RADIUS = 8.0;
   public static final double LOOKOUT_RADIUS = 5.0;
   private static final int STATIC_COOLDOWN = 1800;
   public static final int RESEW_STRING = 2;
   static final int RESEW_COOLDOWN = 6000;
   private static final class_1792[] FAVOURITES = new class_1792[]{class_1802.field_19050, class_1802.field_8276, class_1802.field_8719};
   static final int ASK_COOLDOWN = 6000;
   public static final int RESEW_PERCENT = 25;
   static final int LOOKOUT_GLOW = 100;
   private static final int MEND_COOLDOWN = 24000;
   static final int MEND_PERCENT = 25;
   private static final int THIRD_HAND_LINE_COOLDOWN = 3600;
   private static final int UNTANGLE_COOLDOWN = 600;
   private static final int SCISSORS_COOLDOWN = 6000;
   static final int LOOKOUT_COOLDOWN = 900;

   private static void untangle(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "untangle", now, zM.cooldown())) {
         byte var5 = 6;
         class_2338 var6 = owner.method_24515();
         int var7 = 0;

         for (class_2338 var9 : class_2338.method_10097(var6.method_10069(-var5, -var5, -var5), var6.method_10069(var5, var5, var5))) {
            if (world.method_8320(var9).method_27852(class_2246.field_10343)) {
               world.method_8651(var9, false, girl);
               var7++;
            }
         }

         if (var7 == 0) {
            girl.sayTo(owner, zr.pick(girl, zM.untangleNone()));
         } else {
            zr.cooldown(girl, "untangle", now, 600);
            class_1799 var10 = new class_1799(class_1802.field_8276, Math.min(64, var7));
            if (!owner.method_31548().method_7394(var10)) {
               owner.method_7328(var10, false);
            }

            girl.requestAction("nod_smile");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zM.untangle()), new Object[]{var7}));
         }
      }
   }

   public static boolean isBehind(class_243 from, class_243 look, class_243 at) {
      class_243 var3 = at.method_1020(from).method_18805(1.0, 0.0, 1.0);
      return var3.method_1027() < 1.0E-4 ? false : var3.method_1029().method_1026(look) < -0.35;
   }

   private static void mend(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.getDurability() >= 100) {
         girl.sayTo(owner, zr.pick(girl, zM.mendFull()));
      } else if (!zr.waiting(girl, owner, "mend", now, zM.cooldown())) {
         boolean var5 = owner.method_31549().field_7477;
         int var6 = owner.method_31548().method_7395(new class_1799(class_1802.field_8620));
         int var7 = owner.method_31548().method_7395(new class_1799(class_1802.field_8276));
         if (var5 || var6 >= 0 && var7 >= 0) {
            if (!var5) {
               owner.method_31548().method_5438(var6).method_7934(1);
               owner.method_31548().method_5438(var7).method_7934(1);
            }

            girl.getDurabilityComponent().repair(25);
            zr.cooldown(girl, "mend", now, 24000);
            world.method_8396(null, girl.method_24515(), class_3417.field_15226, class_3419.field_15254, 0.8F, 1.3F);
            world.method_14199(class_2398.field_11211, girl.method_23317(), girl.method_23323(0.6), girl.method_23321(), 8, 0.35, 0.4, 0.35, 0.0);
            girl.requestAction("hand_flex");
            girl.sayTo(owner, zr.pick(girl, zM.mend()));
         } else {
            girl.sayTo(owner, zr.pick(girl, zM.mendNoItems()));
         }
      }
   }

   public static void request(xY girl, class_3222 owner, String action) {
      if (girl.method_37908() instanceof class_3218 var3) {
         long var8 = zr.now(var3);
         if (zr.busy(girl)) {
            girl.sayTo(owner, zr.pick(girl, zM.busy()));
         } else {
            switch (action) {
               case "tangle_ask":
                  ask(girl, owner, var8);
                  break;
               case "tangle_mend":
                  mend(var3, girl, owner, var8);
                  break;
               case "tangle_untangle":
                  untangle(var3, girl, owner, var8);
                  break;
               case "tangle_resew":
                  resew(var3, girl, owner, var8);
                  break;
               case "tangle_stitch":
                  stitch(var3, girl, owner, var8);
            }
         }
      }
   }

   private static void stare(xY girl, class_3222 owner, long now) {
      if (zr.looksInFace(owner, girl) && !(girl.method_5858(owner) > 25.0)) {
         int var4 = STARE.merge(girl.method_5667(), 1, Integer::sum);
         if (var4 >= 6 && zr.ready(girl, "stare", now)) {
            STARE.remove(girl.method_5667());
            zr.cooldown(girl, "stare", now, 4800);
            girl.sayTo(owner, zr.pick(girl, zM.mannerStatic()));
         }
      } else {
         STARE.remove(girl.method_5667());
      }
   }

   static boolean takeString(class_3222 owner, int n) {
      if (owner.method_31549().field_7477) {
         return true;
      } else {
         class_1661 var2 = owner.method_31548();
         if (var2.method_18861(class_1802.field_8276) < n) {
            return false;
         } else {
            for (int var3 = 0; var3 < var2.method_5439() && n > 0; var3++) {
               class_1799 var4 = var2.method_5438(var3);
               if (var4.method_31574(class_1802.field_8276)) {
                  int var5 = Math.min(n, var4.method_7947());
                  var4.method_7934(var5);
                  n -= var5;
               }
            }

            return true;
         }
      }
   }

   private static void staticBurst(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!(owner.method_6032() >= owner.method_6063() / 3.0F) && !(girl.method_5858(owner) > 576.0)) {
         if (zr.ready(girl, "static", now)) {
            List var5 = zr.monsters(world, owner, 8.0);
            if (!var5.isEmpty()) {
               for (class_1308 var7 : var5) {
                  zr.hidden(var7, class_1294.field_5909, 120, 1);
                  zr.hidden(var7, class_1294.field_5911, 120, 0);
                  world.method_14199(class_2398.field_29644, var7.method_23317(), var7.method_23323(0.6), var7.method_23321(), 6, 0.3, 0.4, 0.3, 0.05);
               }

               zr.cooldown(girl, "static", now, 1800);
               world.method_8396(null, girl.method_24515(), class_3417.field_19344, class_3419.field_15254, 0.6F, 1.8F);
               girl.sayTo(owner, zr.pick(girl, zM.staticBurst()));
            }
         }
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      staticBurst(world, girl, owner, now);
      scissors(girl, owner, now);
      stare(girl, owner, now);
      lookout(world, girl, owner, now);
      zJ.tick(girl, now);
   }

   private static void scissors(xY girl, class_3222 owner, long now) {
      if (owner.method_6047().method_31574(class_1802.field_8868) || owner.method_6079().method_31574(class_1802.field_8868)) {
         if (!(girl.method_5858(owner) > 16.0) && zr.ready(girl, "scissors", now)) {
            zr.cooldown(girl, "scissors", now, 6000);
            girl.requestAction("head_tilt_right");
            girl.sayTo(owner, zr.pick(girl, zM.traitScissors()));
         }
      }
   }

   private zH() {
   }

   static void onAttack(xY girl, class_1297 target) {
      if (target instanceof class_1309 var2 && var2.method_5805()) {
         int var3 = HITS.merge(girl.method_5667(), 1, Integer::sum);
         if (var3 >= 3) {
            HITS.put(girl.method_5667(), 0);
            float var4 = (float)girl.method_26825(class_5134.field_23721) * 0.5F;
            var2.field_6008 = 0;
            var2.method_5643(girl.method_48923().method_48812(girl), var4);
            if (girl.method_37908() instanceof class_3218 var5) {
               var5.method_14199(class_2398.field_11205, var2.method_23317(), var2.method_23323(0.6), var2.method_23321(), 6, 0.25, 0.3, 0.25, 0.1);
               long var10 = zr.now(var5);
               if (zr.ready(girl, "third_hand", var10) && girl.method_35057() instanceof class_1657 var8 && girl.method_6051().method_43048(4) == 0) {
                  zr.cooldown(girl, "third_hand", var10, 3600);
                  girl.sayTo(var8, zr.pick(girl, zM.traitThirdHand()));
               }
            }
         }
      }
   }

   private static void lookout(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!(girl.method_5858(owner) > 256.0) && zr.ready(girl, "lookout", now)) {
         class_243 var5 = owner.method_5720().method_18805(1.0, 0.0, 1.0);
         if (!(var5.method_1027() < 1.0E-4)) {
            var5 = var5.method_1029();
            int var6 = 0;

            for (class_1308 var8 : zr.monsters(world, owner, 5.0)) {
               if (isBehind(owner.method_19538(), var5, var8.method_19538()) && var8.method_5858(owner) <= 25.0) {
                  zr.hidden(var8, class_1294.field_5912, 100, 0);
                  var6++;
               }
            }

            if (var6 != 0) {
               zr.cooldown(girl, "lookout", now, 900);
               girl.requestAction("head_tilt_left");
               girl.sayTo(owner, zr.pick(girl, zM.traitLookout()));
            }
         }
      }
   }

   private static void resew(class_3218 world, xY girl, class_3222 owner, long now) {
      class_1799 var5 = owner.method_6047();
      if (!var5.method_7963() || !var5.method_7986()) {
         girl.sayTo(owner, zr.pick(girl, zM.resewNone()));
      } else if (!zr.waiting(girl, owner, "resew", now, zM.cooldown())) {
         if (!takeString(owner, 2)) {
            girl.sayTo(owner, zr.pick(girl, zM.resewNoString()));
         } else {
            var5.method_7974(Math.max(0, var5.method_7919() - var5.method_7936() * 25 / 100));
            zr.cooldown(girl, "resew", now, 6000);
            world.method_8396(null, owner.method_24515(), class_3417.field_15226, class_3419.field_15254, 0.8F, 1.5F);
            world.method_14199(class_2398.field_11211, owner.method_23317(), owner.method_23323(0.6), owner.method_23321(), 6, 0.3, 0.3, 0.3, 0.0);
            girl.requestAction("hand_flex");
            girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zM.resew()), new Object[]{var5.method_7964()}));
         }
      }
   }

   private static void stitch(class_3218 world, xY girl, class_3222 owner, long now) {
      if (owner.method_6032() >= owner.method_6063()) {
         girl.sayTo(owner, zr.pick(girl, zM.stitchFull()));
      } else if (!zr.waiting(girl, owner, "stitch", now, zM.cooldown())) {
         if (!takeString(owner, 1)) {
            girl.sayTo(owner, zr.pick(girl, zM.stitchNoString()));
         } else {
            owner.method_6025(6.0F);
            zr.cooldown(girl, "stitch", now, 3600);
            world.method_14199(class_2398.field_11201, owner.method_23317(), owner.method_23323(0.8), owner.method_23321(), 3, 0.3, 0.2, 0.3, 0.0);
            girl.requestAction("nod_smile");
            girl.sayTo(owner, zr.pick(girl, zM.stitch()));
         }
      }
   }

   private static void ask(xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "ask", now, zM.cooldown())) {
         zr.cooldown(girl, "ask", now, 6000);
         girl.requestAction("head_tilt_left");
         KR var4 = girl.getWishes();
         if (var4.hasActiveWish()) {
            girl.sayTo(owner, class_2561.method_43469(zM.askWish(), new Object[]{var4.describe()}));
         } else if (var4.getState() == KQ.NONE) {
            var4.askSoon();
            girl.sayTo(owner, zM.askWishSoon());
         } else {
            girl.sayTo(owner, zM.askWishNone());
         }

         MoodReason var5 = girl.getMoodReason();
         if (var5 != null && var5 != MoodReason.NONE && girl.method_6051().method_43056()) {
            girl.sayTo(owner, class_2561.method_43469(zM.askMood(), new Object[]{class_2561.method_43471(var5.lineKey(ci.girlId(girl)))}));
         } else {
            class_1792 var6 = FAVOURITES[girl.method_6051().method_43048(FAVOURITES.length)];
            girl.sayTo(owner, class_2561.method_43469(zM.askGift(), new Object[]{new class_1799(var6).method_7964()}));
         }
      }
   }
}
