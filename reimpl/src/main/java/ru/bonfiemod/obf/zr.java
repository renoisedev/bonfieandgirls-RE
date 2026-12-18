package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityCombatEvents.AfterKilledOtherEntity;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDamage;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents.AllowDeath;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents;
import net.fabricmc.fabric.api.message.v1.ServerMessageEvents.ChatMessage;
import net.minecraft.class_1282;
import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_1297;
import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_1802;
import net.minecraft.class_2338;
import net.minecraft.class_243;
import net.minecraft.class_2561;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_3489;
import net.minecraft.class_3532;
import ru.bonfiemod.chatter.SpeechPriority;
import ru.bonfiemod.entity.companion.CompanionVariant;
import java.util.UUID;
import net.minecraft.class_1937;
import net.minecraft.class_2374;
import ru.bonfiemod.obf.Fb;
import ru.bonfiemod.obf.rV;
import ru.bonfiemod.obf.tP;
import ru.bonfiemod.obf.xB;
import ru.bonfiemod.obf.xC;
import ru.bonfiemod.obf.xL;
import ru.bonfiemod.obf.xM;
import ru.bonfiemod.obf.xY;
import ru.bonfiemod.obf.yC;
import ru.bonfiemod.obf.yD;
import ru.bonfiemod.obf.yF;
import ru.bonfiemod.obf.yG;
import ru.bonfiemod.obf.yc;
import ru.bonfiemod.obf.yd;
import ru.bonfiemod.obf.yh;
import ru.bonfiemod.obf.yi;
import ru.bonfiemod.obf.yj;
import ru.bonfiemod.obf.yk;
import ru.bonfiemod.obf.ym;
import ru.bonfiemod.obf.yn;
import ru.bonfiemod.obf.yq;
import ru.bonfiemod.obf.yr;
import ru.bonfiemod.obf.ys;
import ru.bonfiemod.obf.yt;
import ru.bonfiemod.obf.zD;
import ru.bonfiemod.obf.zN;
import ru.bonfiemod.obf.zO;
import ru.bonfiemod.obf.zQ;
import ru.bonfiemod.obf.zR;
import ru.bonfiemod.obf.zj;
import ru.bonfiemod.obf.zk;
import ru.bonfiemod.obf.zs;
import ru.bonfiemod.obf.zu;
import ru.bonfiemod.obf.zy;

public final class zr {
   static final String[] ENNI_DIRECTIONS = new String[]{
      "bonfie.enni.dir.s",
      "bonfie.enni.dir.sw",
      "bonfie.enni.dir.w",
      "bonfie.enni.dir.nw",
      "bonfie.enni.dir.n",
      "bonfie.enni.dir.ne",
      "bonfie.enni.dir.e",
      "bonfie.enni.dir.se"
   };
   static final String[] LOLBIT_DIRECTIONS = new String[]{
      "bonfie.lolbit.dir.s",
      "bonfie.lolbit.dir.sw",
      "bonfie.lolbit.dir.w",
      "bonfie.lolbit.dir.nw",
      "bonfie.lolbit.dir.n",
      "bonfie.lolbit.dir.ne",
      "bonfie.lolbit.dir.e",
      "bonfie.lolbit.dir.se"
   };
   static final Map<String, Long> READY = new HashMap<>();
   static final String[] BALLORA_DIRECTIONS = new String[]{
      "bonfie.ballora.dir.s",
      "bonfie.ballora.dir.sw",
      "bonfie.ballora.dir.w",
      "bonfie.ballora.dir.nw",
      "bonfie.ballora.dir.n",
      "bonfie.ballora.dir.ne",
      "bonfie.ballora.dir.e",
      "bonfie.ballora.dir.se"
   };
   static final int PERIOD = 10;

   static boolean likes(CompanionVariant v, class_1799 s) {
      return switch (v) {
         case ANKHA -> s.method_31574(class_1802.field_8695)
            || s.method_31574(class_1802.field_8397)
            || s.method_31574(class_1802.field_33402)
            || s.method_31574(class_1802.field_8463);
         case VILMA -> s.method_31574(class_1802.field_8620) || s.method_31574(class_1802.field_8675);
         case ELIZA -> s.method_31574(class_1802.field_8423) || s.method_31574(class_1802.field_8741) || s.method_31574(class_1802.field_8479);
         case ENNI -> s.method_31574(class_1802.field_8725) || s.method_31574(class_1802.field_27022);
         case FLUTTERSHY -> s.method_31573(class_3489.field_20344) || s.method_31574(class_1802.field_8279) || s.method_31574(class_1802.field_17528);
         case RORRE -> s.method_31574(class_1802.field_8674)
            || s.method_31574(class_1802.field_8598)
            || s.method_31574(class_1802.field_8895)
            || s.method_31574(class_1802.field_8251);
         case TSIRA -> s.method_31574(class_1802.field_17346) || s.method_31574(class_1802.field_8187) || s.method_31574(class_1802.field_8135);
         default -> false;
      };
   }

   static String[] tierDown(CompanionVariant v) {
      return switch (v) {
         case BALLORA -> xM.tierDown();
         case FFREDDY -> yr.tierDown();
         case FFOXY -> yn.tierDown();
         case LOLBIT -> yD.tierDown();
         case ANKHA -> xC.tierDown();
         case VILMA -> zR.tierDown();
         case ELIZA -> yd.tierDown();
         case ENNI -> yi.tierDown();
         case FLUTTERSHY -> yt.tierDown();
         case RORRE -> zk.tierDown();
         case TSIRA -> zO.tierDown();
         case MAKIMA -> yG.tierDown();
         case FEMMI -> yk.tierDown();
         default -> new String[]{"bonfie.ballora.harmony.down.1"};
      };
   }

   static void onCare(xY girl) {
      if (girl.getVariant() == CompanionVariant.VILMA) {
         zQ.appease(girl, girl.method_35057() instanceof class_1657 var3 ? var3 : null, 2.0F);
      } else {
         addScale(girl, girl.method_35057() instanceof class_1657 var1 ? var1 : null, 1.5F);
         if (girl.getVariant() == CompanionVariant.RORRE) {
            zj.onCare(girl);
         }
      }
   }

   static boolean waiting(xY xY2, class_3222 class_32222, String string, long l, String[] stringArray) {
        Long l2 = READY.get((((UUID)xY2.method_5667()) + ":" + (string)));
        if (l2 == null || l >= l2) {
            return false;
        }
        long l3 = Math.max(1L, (l2 - l + 19L) / 20L);
        xY2.sayTo((class_1657)class_32222, (class_2561)class_2561.method_43469((String)zr.pick(xY2, stringArray), (Object[])new Object[]{l3}));
        return true;
    }

   static String tierUp(CompanionVariant v, int tier) {
      return switch (v) {
         case BALLORA -> xM.tierUp(tier);
         case FFREDDY -> yr.tierUp(tier);
         case FFOXY -> yn.tierUp(tier);
         case LOLBIT -> yD.tierUp(tier);
         case ANKHA -> xC.tierUp(tier);
         case VILMA -> zR.tierUp(tier);
         case ELIZA -> yd.tierUp(tier);
         case ENNI -> yi.tierUp(tier);
         case FLUTTERSHY -> yt.tierUp(tier);
         case RORRE -> zk.tierUp(tier);
         case TSIRA -> zO.tierUp(tier);
         case MAKIMA -> yG.tierUp(tier);
         case FEMMI -> yk.tierUp(tier);
         default -> null;
      };
   }

   static boolean onItemClick(xY girl, class_1657 player, class_1799 stack) {
      if (player instanceof class_3222 var3 && girl.method_6171(player)) {
         return switch (girl.getVariant()) {
            case FFREDDY -> yq.handIn(girl, var3, stack);
            case LOLBIT -> yC.handIn(girl, var3, stack);
            default -> false;
         };
      } else {
         return false;
      }
   }

   static void addScale(xY girl, class_1657 player, float delta) {
      if (delta > 0.0F && girl.getVariant() == CompanionVariant.VILMA) {
         delta *= zQ.obsessionGrowth(girl);
      }

      addScaleExact(girl, player, delta);
   }

   static String direction(CompanionVariant v, double dx, double dz) {
      String[] var5 = switch (v) {
         case LOLBIT -> LOLBIT_DIRECTIONS;
         case ENNI -> ENNI_DIRECTIONS;
         default -> BALLORA_DIRECTIONS;
      };
      return var5[sector(dx, dz)];
   }

   static void onAnyGift(xY girl, class_1657 player, class_1799 stack) {
      float var3 = 3.0F;
      if (girl.getVariant() == CompanionVariant.LOLBIT
         && (
            stack.method_31574(class_1802.field_8725)
               || stack.method_31574(class_1802.field_27022)
               || stack.method_31574(class_1802.field_8537)
               || stack.method_31574(class_1802.field_8793)
         )) {
         var3 = 6.0F;
      }

      if (girl.getVariant() == CompanionVariant.FFREDDY
         && stack.method_19267()
         && (
            stack.method_31574(class_1802.field_17534)
               || stack.method_31574(class_1802.field_8423)
               || stack.method_31574(class_1802.field_8741)
               || stack.method_31574(class_1802.field_20417)
               || stack.method_31574(class_1802.field_16998)
         )) {
         var3 = 6.0F;
      }

      if (likes(girl.getVariant(), stack)) {
         var3 = 6.0F;
      }

      if (girl.getVariant() == CompanionVariant.VILMA) {
         zQ.appease(girl, player, var3);
      } else {
         addScale(girl, player, var3);
      }
   }

   static long now(class_3218 world) {
      return world.method_8503().method_30002().method_8510();
   }

   static boolean dodges(xY girl, class_1282 source, float amount) {
      return switch (girl.getVariant()) {
         case BALLORA -> xL.pirouette(girl, source);
         case VILMA -> zQ.burns(girl, source, amount);
         case TSIRA -> zN.tailDodge(girl, source, amount);
         default -> false;
      };
   }

   static void addScaleExact(xY girl, class_1657 player, float delta) {
      if (!girl.method_37908().field_9236) {
         int var3 = girl.sisterScale().add(delta);
         if (var3 != 0) {
            class_1657 var4 = player != null ? player : (girl.method_35057() instanceof class_1657 var5 ? var5 : null);
            if (var4 != null && var4.method_37908() == girl.method_37908() && !(var4.method_5858(girl) > 1024.0)) {
               int var7 = girl.sisterScale().tier();
               String var8 = var3 > 0 ? tierUp(girl.getVariant(), var7) : pick(girl, tierDown(girl.getVariant()));
               if (var8 != null) {
                  if (var3 > 0) {
                     girl.triggerGiftWowFace(40);
                  } else {
                     girl.triggerThoughtfulFace(60);
                  }

                  girl.sayTo(var4, var8, SpeechPriority.REACTION, "sister_tier");
               }
            }
         }
      }
   }

   static boolean word(String text, String w) {
      int var2 = 0;

      while (true) {
         int var3 = text.indexOf(w, var2);
         if (var3 < 0) {
            return false;
         }

         int var4 = var3 + w.length();
         boolean var5 = var3 == 0 || !Character.isLetter(text.charAt(var3 - 1));
         boolean var6 = var4 == text.length() || !Character.isLetter(text.charAt(var4));
         if (var5 && var6) {
            return true;
         }

         var2 = var3 + 1;
      }
   }

   static void shedAggro(class_3218 world, class_1309 who, double radius) {
      for (class_1308 var5 : world.method_8390(class_1308.class, who.method_5829().method_1014(radius), m -> m.method_5805() && m.method_5968() == who)) {
         var5.method_5980(null);
         var5.method_5942().method_6340();
      }
   }

   static void onChat(class_3222 player, String raw) {
      if (player.method_37908() instanceof class_3218 var2) {
         String var6 = raw.toLowerCase(Locale.ROOT);

         for (xY var5 : var2.method_8390(
            xY.class,
            player.method_5829().method_1014(32.0),
            g -> g.method_5805() && g.method_6171(player) && g.getVariant().hasSisterKit() && !g.isPoweredOff() && !g.isDlcDormant()
         )) {
            switch (var5.getVariant()) {
               case BALLORA:
                  xL.onChat(var2, var5, player, var6);
                  break;
               case FFREDDY:
                  yq.onChat(var2, var5, player, var6);
               case FFOXY:
               default:
                  break;
               case LOLBIT:
                  yC.onChat(var2, var5, player, raw, var6);
                  break;
               case ANKHA:
                  xB.onChat(var2, var5, player, var6);
            }
         }
      }
   }

   static int sector(double dx, double dz) {
      double var4 = Math.toDegrees(Math.atan2(-dx, dz));
      return Math.floorMod((int)Math.round(var4 / 45.0), 8);
   }

   static List<class_1308> monsters(class_3218 world, class_1297 around, double radius) {
      return world.method_8390(class_1308.class, around.method_5829().method_1014(radius), m -> m.method_5805() && m instanceof class_1569);
   }

   static void scaleStatus(xY girl, class_3222 owner) {
      zu var2 = girl.sisterScale();

      String var3 = switch (girl.getVariant()) {
         case MAKIMA -> "bonfie.makima.scale.status";
         case FEMMI -> "bonfie.femmi.scale.status";
         default -> "bonfie.sister_location.scale.status";
      };
      girl.sayTo(
         owner,
         class_2561.method_43469(
            var3,
            new Object[]{
               class_2561.method_43471(scaleName(girl.getVariant())),
               class_2561.method_43471(tierName(girl.getVariant(), var2.tier())),
               var2.tier(),
               Math.round(var2.value())
            }
         )
      );
   }

   static void register() {
      ServerMessageEvents.CHAT_MESSAGE.register((ChatMessage)(message, sender, params) -> onChat(sender, message.method_46291().getString()));
      ServerLivingEntityEvents.ALLOW_DAMAGE
         .register((AllowDamage)(entity, source, amount) -> !(entity instanceof class_3222 var3 && yC.catchFall(var3, source)));
      ServerLivingEntityEvents.ALLOW_DAMAGE.register((AllowDamage)(entity, source, amount) -> {
         if (!entity.method_37908().field_9236) {
            ys.observeDamage(entity, source);
         }

         return true;
      });
      ServerLivingEntityEvents.ALLOW_DEATH.register((AllowDeath)(entity, source, amount) -> {
         if (!(entity instanceof class_3222 var3)) {
            return entity instanceof xY var4 ? !zQ.revive(var4, source) : true;
         } else {
            return zD.isAxe(source) || !xB.saveOwner(var3, source);
         }
      });
      ServerEntityCombatEvents.AFTER_KILLED_OTHER_ENTITY.register((AfterKilledOtherEntity)(world, killer, killed) -> {
         if (killer instanceof class_3222 var3) {
            yc.onOwnerKill(var3, killed);
         }
      });
      yj.register();
      zQ.register();
      zD.register();
      zy.register();
   }

   static boolean ready(xY xY2, String string, long l) {
        return l >= READY.getOrDefault((((UUID)xY2.method_5667()) + ":" + (string)), 0L);
    }

   static void afterHurt(xY girl, class_1282 source) {
      zs.onHurt(girl);
      if (girl.getVariant() == CompanionVariant.LOLBIT) {
         yC.reboot(girl);
      }

      if (girl.getVariant() == CompanionVariant.BALLORA) {
         addScale(girl, null, -1.5F);
      }

      switch (girl.getVariant()) {
         case ENNI:
            yh.voices(girl);
            addScale(girl, null, -1.0F);
            break;
         case FLUTTERSHY:
            addScale(girl, null, -1.5F);
            break;
         case RORRE:
            zj.glitch(girl);
      }
   }

   public static String tierNameKey(CompanionVariant v, int tier) {
      return tierName(v, tier);
   }

   static String tierName(CompanionVariant v, int tier) {
      int var2 = class_3532.method_15340(tier, 1, 3);

      String[] var3 = switch (v) {
         case FFREDDY -> new String[]{"bonfie.ffreddy.scale.tier.1", "bonfie.ffreddy.scale.tier.2", "bonfie.ffreddy.scale.tier.3"};
         case FFOXY -> new String[]{"bonfie.ffoxy.scale.tier.1", "bonfie.ffoxy.scale.tier.2", "bonfie.ffoxy.scale.tier.3"};
         case LOLBIT -> new String[]{"bonfie.lolbit.scale.tier.1", "bonfie.lolbit.scale.tier.2", "bonfie.lolbit.scale.tier.3"};
         case ANKHA -> new String[]{"bonfie.ankha.scale.tier.1", "bonfie.ankha.scale.tier.2", "bonfie.ankha.scale.tier.3"};
         case VILMA -> new String[]{"bonfie.vilma.scale.tier.1", "bonfie.vilma.scale.tier.2", "bonfie.vilma.scale.tier.3"};
         case ELIZA -> new String[]{"bonfie.eliza.scale.tier.1", "bonfie.eliza.scale.tier.2", "bonfie.eliza.scale.tier.3"};
         case ENNI -> new String[]{"bonfie.enni.scale.tier.1", "bonfie.enni.scale.tier.2", "bonfie.enni.scale.tier.3"};
         case FLUTTERSHY -> new String[]{"bonfie.fluttershy.scale.tier.1", "bonfie.fluttershy.scale.tier.2", "bonfie.fluttershy.scale.tier.3"};
         case RORRE -> new String[]{"bonfie.rorre.scale.tier.1", "bonfie.rorre.scale.tier.2", "bonfie.rorre.scale.tier.3"};
         case TSIRA -> new String[]{"bonfie.tsira.scale.tier.1", "bonfie.tsira.scale.tier.2", "bonfie.tsira.scale.tier.3"};
         case MAKIMA -> new String[]{"bonfie.makima.scale.tier.1", "bonfie.makima.scale.tier.2", "bonfie.makima.scale.tier.3"};
         case FEMMI -> new String[]{"bonfie.femmi.scale.tier.1", "bonfie.femmi.scale.tier.2", "bonfie.femmi.scale.tier.3"};
         default -> new String[]{"bonfie.ballora.scale.tier.1", "bonfie.ballora.scale.tier.2", "bonfie.ballora.scale.tier.3"};
      };
      return var3[var2 - 1];
   }

   public static void onAdvancement(class_3222 player, class_2561 title) {
      yq.announce(player, title);
   }

   public static void request(xY girl, class_3222 owner, String action) {
      if (girl.method_37908() instanceof class_3218 var3) {
         long var6 = now(var3);
         if (action.endsWith("_scale")) {
            scaleStatus(girl, owner);
         } else if (action.contains("_face_")) {
            zs.request(girl, owner, action);
         } else {
            switch (girl.getVariant()) {
               case BALLORA:
                  xL.request(var3, girl, owner, action, var6);
                  break;
               case FFREDDY:
                  yq.request(var3, girl, owner, action, var6);
                  break;
               case FFOXY:
                  ym.request(var3, girl, owner, action, var6);
                  break;
               case LOLBIT:
                  yC.request(var3, girl, owner, action, var6);
                  break;
               case ANKHA:
                  xB.request(var3, girl, owner, action, var6);
                  break;
               case VILMA:
                  zQ.request(var3, girl, owner, action, var6);
                  break;
               case ELIZA:
                  yc.request(var3, girl, owner, action, var6);
                  break;
               case ENNI:
                  yh.request(var3, girl, owner, action, var6);
                  break;
               case FLUTTERSHY:
                  ys.request(var3, girl, owner, action, var6);
                  break;
               case RORRE:
                  zj.request(var3, girl, owner, action, var6);
                  break;
               case TSIRA:
                  zN.request(var3, girl, owner, action, var6);
                  break;
               case MAKIMA:
                  yF.request(var3, girl, owner, action, var6);
                  break;
               case FEMMI:
                  yj.request(var3, girl, owner, action, var6);
            }
         }
      }
   }

   static class_243 spotNear(class_3218 world, xY girl, class_243 around, float yaw) {
      double[][] var4 = new double[][]{{0.0, -1.6}, {-1.6, 0.6}, {1.6, 0.6}, {-1.2, -1.2}, {1.2, -1.2}, {0.0, 1.8}};
      float var5 = yaw * (float) (Math.PI / 180.0);
      double var6 = class_3532.method_15374(var5);
      double var8 = class_3532.method_15362(var5);

      for (double[] var13 : var4) {
         double var14 = around.field_1352 + var13[0] * var8 - var13[1] * var6;
         double var16 = around.field_1350 + var13[0] * var6 + var13[1] * var8;

         for (int var18 = 0; var18 <= 2; var18++) {
            class_243 var19 = new class_243(var14, Math.floor(around.field_1351) + var18, var16);
            if (world.method_8587(girl, girl.method_18377(girl.method_18376()).method_30757(var19))
               && !world.method_8320(class_2338.method_49638(var19).method_10074()).method_26215()) {
               return var19;
            }
         }
      }

      return null;
   }

   zr() {
   }

   static void onGift(xY girl, class_1657 player, String kind) {
      if (girl.getVariant() == CompanionVariant.VILMA) {
         zQ.appease(girl, player, 10.0F);
      } else {
         addScale(girl, player, 8.0F);
      }
   }

   static String pick(xY girl, String[] pool) {
      return pool[girl.method_6051().method_43048(pool.length)];
   }

   static void onAttack(xY girl, class_1297 target) {
      switch (girl.getVariant()) {
         case FFREDDY:
            yq.bite(girl, target);
            break;
         case FFOXY:
            ym.backstab(girl, target);
            break;
         case LOLBIT:
            yC.glitchHit(girl, target);
         case ANKHA:
         case ELIZA:
         default:
            break;
         case VILMA:
            zQ.onAttack(girl, target);
            break;
         case ENNI:
            yh.voices(girl);
      }
   }

   static boolean holdsInPlace(xY girl) {
      return girl.getVariant() == CompanionVariant.FFOXY && ym.holding(girl);
   }

   static void selfTick(xY girl) {
      if (girl.method_37908() instanceof class_3218 var1) {
         long var4 = now(var1);
         switch (girl.getVariant()) {
            case BALLORA:
               xL.selfTick(var1, girl, var4);
               break;
            case FFREDDY:
               yq.selfTick(var1, girl, var4);
               break;
            case FFOXY:
               ym.selfTick(var1, girl, var4);
               break;
            case LOLBIT:
               yC.selfTick(var1, girl, var4);
               break;
            case ANKHA:
               xB.selfTick(var1, girl, var4);
               break;
            case VILMA:
               zQ.selfTick(var1, girl, var4);
               break;
            case ELIZA:
               yc.selfTick(var1, girl, var4);
               break;
            case ENNI:
               yh.selfTick(var1, girl, var4);
               break;
            case FLUTTERSHY:
               ys.selfTick(var1, girl, var4);
               break;
            case RORRE:
               zj.selfTick(var1, girl, var4);
               break;
            case TSIRA:
               zN.selfTick(var1, girl, var4);
               break;
            case MAKIMA:
               yF.selfTick(var1, girl, var4);
               break;
            case FEMMI:
               yj.selfTick(var1, girl, var4);
         }
      }
   }

   static boolean isCompliment(String text) {
      for (String var4 : new String[]{
         "красив", "прекрас", "очарова", "восхит", "милая", "чудесн", "великолеп", "изящн", "beautiful", "pretty", "gorgeous", "lovely", "cute", "graceful"
      }) {
         if (text.contains(var4)) {
            return true;
         }
      }

      return false;
   }

   static boolean busy(xY girl) {
      return girl.isPoweredOff()
         || girl.method_5765()
         || girl.method_5782()
         || girl.getContactAction() != null
         || girl.isInNovelScene()
         || girl.isHandInHand()
         || girl.isLyingInBed()
         || girl.method_6113()
         || girl.isDancing()
         || girl.isLoopDancing()
         || tP.active(girl)
         || Fb.active(girl)
         || rV.playing(girl)
         || girl.getVariant() == CompanionVariant.VILMA && zy.isBusy(girl);
   }

   static void cooldown(xY xY2, String string, long l, int n) {
        READY.put((String)((Object)(((UUID)xY2.method_5667()) + ":" + (string))), l + (long)n);
    }

   static boolean looksInFace(class_3222 owner, xY girl) {
      if (owner.method_37908() != girl.method_37908()) {
         return false;
      } else {
         class_243 var2 = girl.method_33571().method_1020(owner.method_33571());
         double var3 = var2.method_1033();
         return !(var3 > 8.0) && !(var3 < 0.5) ? owner.method_5828(1.0F).method_1026(var2.method_1021(1.0 / var3)) > 0.97 && owner.method_6057(girl) : false;
      }
   }

   static void tick(class_3218 world, xY girl, class_3222 owner, long now) {
      zs.tick(girl, now);
      switch (girl.getVariant()) {
         case BALLORA:
            xL.tick(world, girl, owner, now);
            break;
         case FFREDDY:
            yq.tick(world, girl, owner, now);
            break;
         case FFOXY:
            ym.tick(world, girl, owner, now);
            break;
         case LOLBIT:
            yC.tick(world, girl, owner, now);
            break;
         case ANKHA:
            xB.tick(world, girl, owner, now);
            break;
         case VILMA:
            zQ.tick(world, girl, owner, now);
            break;
         case ELIZA:
            yc.tick(world, girl, owner, now);
            break;
         case ENNI:
            yh.tick(world, girl, owner, now);
            break;
         case FLUTTERSHY:
            ys.tick(world, girl, owner, now);
            break;
         case RORRE:
            zj.tick(world, girl, owner, now);
            break;
         case TSIRA:
            zN.tick(world, girl, owner, now);
            break;
         case MAKIMA:
            yF.tick(world, girl, owner, now);
            break;
         case FEMMI:
            yj.tick(world, girl, owner, now);
      }
   }

   public static String scaleName(CompanionVariant v) {
      return switch (v) {
         case FFREDDY -> "bonfie.ffreddy.scale.name";
         case FFOXY -> "bonfie.ffoxy.scale.name";
         case LOLBIT -> "bonfie.lolbit.scale.name";
         case ANKHA -> "bonfie.ankha.scale.name";
         case VILMA -> "bonfie.vilma.scale.name";
         case ELIZA -> "bonfie.eliza.scale.name";
         case ENNI -> "bonfie.enni.scale.name";
         case FLUTTERSHY -> "bonfie.fluttershy.scale.name";
         case RORRE -> "bonfie.rorre.scale.name";
         case TSIRA -> "bonfie.tsira.scale.name";
         case MAKIMA -> "bonfie.makima.scale.name";
         case FEMMI -> "bonfie.femmi.scale.name";
         default -> "bonfie.ballora.scale.name";
      };
   }

   static void hidden(class_1309 who, class_1291 effect, int ticks, int amp) {
      who.method_6092(new class_1293(effect, ticks, amp, true, false, true));
   }
}
