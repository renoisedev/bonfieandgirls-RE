package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1282;
import net.minecraft.class_1294;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_2398;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3417;
import net.minecraft.class_3419;
import net.minecraft.class_3481;
import net.minecraft.class_3532;
import net.minecraft.class_3922;
import ru.bonfiemod.chatter.SpeechPriority;

public final class zN {
   static final int TAIL_MINUTES = 5;
   private static final Map<UUID, Long> TAIL_BACK_AT = new HashMap<>();
   private static final Map<UUID, Long> CLOAK_UNTIL = new HashMap<>();
   private static final int CHAMELEON_COOLDOWN = 1800;
   private static final float STRONG_HIT = 6.0F;
   private static final int HERBS_COOLDOWN = 2400;
   static final int CHAMELEON_SECONDS = 10;
   private static final int SUNBATH_COOLDOWN = 6000;

   private static boolean campfireNear(class_3218 world, class_2338 center) {
      for (class_2338 var3 : class_2338.method_10097(center.method_10069(-5, -2, -5), center.method_10069(5, 2, 5))) {
         class_2680 var4 = world.method_8320(var3);
         if (var4.method_26164(class_3481.field_23799) && class_3922.method_23896(var4)) {
            return true;
         }
      }

      return false;
   }

   static void selfTick(class_3218 world, xY girl, long now) {
      Long var4 = CLOAK_UNTIL.get(girl.method_5667());
      if (var4 != null) {
         if (now > var4) {
            CLOAK_UNTIL.remove(girl.method_5667());
         } else {
            zr.shedAggro(world, girl, 16.0);
         }
      }

      Long var5 = TAIL_BACK_AT.get(girl.method_5667());
      if (var5 != null && now >= var5) {
         TAIL_BACK_AT.remove(girl.method_5667());
         if (girl.method_35057() instanceof class_3222 var6 && var6.method_37908() == world && var6.method_5858(girl) < 1024.0) {
            girl.sayTo(var6, zr.pick(girl, zO.traitTailBack()), SpeechPriority.REACTION, "tsira_tail_back");
         }
      }
   }

   private static boolean dropTail(class_3218 world, xY girl, class_1309 foe, long now) {
      class_243 var5 = girl.method_19538().method_1020(foe.method_19538()).method_18805(1.0, 0.0, 1.0);
      if (var5.method_1027() < 1.0E-4) {
         var5 = new class_243(1.0, 0.0, 0.0);
      }

      class_243 var6 = girl.method_19538().method_1019(var5.method_1029().method_1021(5.0));
      float var7 = (float)Math.toDegrees(Math.atan2(-var5.field_1352, var5.field_1350));
      class_243 var8 = zr.spotNear(world, girl, var6, var7);
      if (var8 == null) {
         return false;
      } else {
         TAIL_BACK_AT.put(girl.method_5667(), now + 6000L);
         world.method_14199(class_2398.field_11203, girl.method_23317(), girl.method_23323(0.3), girl.method_23321(), 14, 0.3, 0.3, 0.3, 0.03);
         world.method_8396(null, girl.method_24515(), class_3417.field_15148, class_3419.field_15254, 1.0F, 0.8F);
         girl.method_5942().method_6340();
         girl.method_5859(var8.field_1352, var8.field_1351, var8.field_1350);
         if (foe instanceof class_1308 var9 && var9.method_5968() == girl) {
            var9.method_5980(null);
         }

         if (girl.method_35057() instanceof class_3222 var11 && var11.method_37908() == world && var11.method_5858(girl) < 1024.0) {
            girl.sayTo(var11, zr.pick(girl, zO.abilityTail()), SpeechPriority.REACTION, "tsira_tail");
         }

         return true;
      }
   }

   private static boolean sunny(class_3218 world, xY girl) {
      class_2338 var2 = girl.method_24515().method_10084();
      return world.method_8530()
         && world.method_8311(var2)
         && !world.method_8520(var2)
         && !((class_1959)world.method_23753(var2).comp_349()).method_33599(var2);
   }

   private static void tail(class_3218 world, xY girl, class_3222 owner, long now) {
      Long var5 = TAIL_BACK_AT.get(girl.method_5667());
      if (var5 != null && now < var5) {
         int var13 = Math.max(1, class_3532.method_15386((float)(var5 - now) / 1200.0F));
         girl.sayTo(owner, class_2561.method_43469(zr.pick(girl, zO.abilityTailNone()), new Object[]{var13}));
      } else if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zO.busy()));
      } else {
         class_1308 var6 = null;
         double var7 = Double.MAX_VALUE;

         for (class_1308 var10 : zr.monsters(world, girl, 10.0)) {
            double var11 = var10.method_5858(girl);
            if (var11 < var7) {
               var7 = var11;
               var6 = var10;
            }
         }

         if (var6 == null) {
            girl.sayTo(owner, zr.pick(girl, zO.traitTailBack()));
         } else {
            dropTail(world, girl, var6, now);
         }
      }
   }

   private zN() {
   }

   private static void chameleon(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "chameleon", now, zO.cooldown())) {
         zr.cooldown(girl, "chameleon", now, 1800);
         CLOAK_UNTIL.put(girl.method_5667(), now + 200L);
         zr.shedAggro(world, girl, 16.0);
         world.method_14199(class_2398.field_11211, girl.method_23317(), girl.method_23323(0.5), girl.method_23321(), 16, 0.4, 0.8, 0.4, 0.02);
         girl.sayTo(owner, zr.pick(girl, zO.abilityChameleon()));
         zr.addScale(girl, owner, 1.0F);
      }
   }

   private static void sunbath(class_3218 world, xY girl, class_3222 owner, long now) {
      if (zr.busy(girl)) {
         girl.sayTo(owner, zr.pick(girl, zO.busy()));
      } else if (!sunny(world, girl)) {
         girl.sayTo(owner, zr.pick(girl, zO.abilitySunbathCold()));
      } else if (!zr.waiting(girl, owner, "sunbath", now, zO.cooldown())) {
         zr.cooldown(girl, "sunbath", now, 6000);
         girl.method_6025(girl.method_6063() * 0.4F);
         girl.setEnergy(Math.min(100, girl.getEnergy() + 15));
         world.method_14199(class_2398.field_29642, girl.method_23317(), girl.method_23323(0.8), girl.method_23321(), 14, 0.4, 0.6, 0.4, 0.02);
         girl.requestAction("stretch");
         girl.sayTo(owner, zr.pick(girl, zO.abilitySunbath()));
         zr.addScale(girl, owner, 3.0F);
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      if (girl.method_6051().method_43057() < 0.0011904762F) {
         String[] var5 = girl.method_6051().method_43048(3) == 0 ? zO.mannerHiss() : zO.mannerStone();
         girl.sayTo(owner, zr.pick(girl, var5), SpeechPriority.AMBIENT, "tsira_manner");
      }

      if (now % 600L < 10L) {
         class_2338 var8 = girl.method_24515().method_10084();
         boolean var6 = ((class_1959)world.method_23753(var8).comp_349()).method_33599(var8) || !world.method_8530() && world.method_8311(var8);
         boolean var7 = sunny(world, girl) || campfireNear(world, girl.method_24515());
         if (girl.method_5799()) {
            zr.addScale(girl, owner, -1.0F);
         } else if (var7) {
            zr.addScale(girl, owner, 1.0F);
            if (zr.ready(girl, "warm_line", now) && girl.method_6051().method_43048(4) == 0) {
               zr.cooldown(girl, "warm_line", now, 12000);
               girl.sayTo(owner, zr.pick(girl, zO.traitWarm()), SpeechPriority.AMBIENT, "tsira_warm");
            }
         } else if (var6) {
            zr.addScale(girl, owner, -0.5F);
            if (zr.ready(girl, "cold_line", now) && girl.method_6051().method_43048(4) == 0) {
               zr.cooldown(girl, "cold_line", now, 12000);
               girl.sayTo(owner, zr.pick(girl, zO.traitCold()), SpeechPriority.AMBIENT, "tsira_cold");
            }
         }
      }
   }

   static void request(class_3218 world, xY girl, class_3222 owner, String action, long now) {
      switch (action) {
         case "tsira_chameleon":
            chameleon(world, girl, owner, now);
            break;
         case "tsira_herbs":
            herbs(world, girl, owner, now);
            break;
         case "tsira_sunbath":
            sunbath(world, girl, owner, now);
            break;
         case "tsira_tail":
            tail(world, girl, owner, now);
      }
   }

   private static void herbs(class_3218 world, xY girl, class_3222 owner, long now) {
      if (!zr.waiting(girl, owner, "herbs", now, zO.cooldown())) {
         zr.cooldown(girl, "herbs", now, 2400);
         owner.method_6025(6.0F);
         owner.method_6016(class_1294.field_5899);
         owner.method_6016(class_1294.field_5920);
         zr.hidden(owner, class_1294.field_5924, 100, 0);
         world.method_14199(class_2398.field_17741, owner.method_23317(), owner.method_23323(0.7), owner.method_23321(), 14, 0.3, 0.5, 0.3, 0.02);
         world.method_8396(null, owner.method_24515(), class_3417.field_20615, class_3419.field_15248, 0.8F, 1.1F);
         girl.requestAction("gift_soft");
         girl.sayTo(owner, zr.pick(girl, zO.abilityHerbs()));
         zr.addScale(girl, owner, 1.5F);
      }
   }

   static boolean tailDodge(xY girl, class_1282 source, float amount) {
      if (amount < 6.0F || !(source.method_5529() instanceof class_1309 var3 && var3 != girl.method_35057())) {
         return false;
      } else if (girl.method_37908() instanceof class_3218 var8) {
         long var9 = zr.now(var8);
         Long var7 = TAIL_BACK_AT.get(girl.method_5667());
         return var7 != null && var9 < var7 ? false : dropTail(var8, girl, var3, var9);
      } else {
         return false;
      }
   }
}
