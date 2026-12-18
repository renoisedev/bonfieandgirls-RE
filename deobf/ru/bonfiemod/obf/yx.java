package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Optional;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.function.BiPredicate;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents.ServerStopped;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents.EndTick;
import net.fabricmc.fabric.api.event.player.UseEntityCallback;
import net.minecraft.class_1268;
import net.minecraft.class_1269;
import net.minecraft.class_1297;
import net.minecraft.class_1657;
import net.minecraft.class_1937;
import net.minecraft.class_238;
import net.minecraft.class_2382;
import net.minecraft.class_243;
import net.minecraft.class_2960;
import net.minecraft.class_3222;
import net.minecraft.class_3419;
import net.minecraft.class_3532;
import net.minecraft.class_3959;
import net.minecraft.class_3965;
import net.minecraft.class_3966;
import net.minecraft.class_239.class_240;
import net.minecraft.class_3959.class_242;
import net.minecraft.class_3959.class_3960;
import net.minecraft.server.MinecraftServer;

public final class yx {
   private static final Map<yu, yw> PENDING = new HashMap<>();
   public static final int COOLDOWN = 20;
   private static final String[] LINES = new String[]{
      "bonfie.frenni.nose.0", "bonfie.frenni.nose.1", "bonfie.frenni.nose.2", "bonfie.frenni.nose.3", "bonfie.frenni.nose.4"
   };
   private static final Map<xY, Integer> READY = new WeakHashMap<>();
   public static final class_2960 SOUND_ID = new class_2960("bonfie", "frenni_nose");
   private static BiPredicate<class_1657, xY> clientHit = (player, girl) -> false;
   private static final Map<xY, Integer> LAST_LINE = new WeakHashMap<>();

   private yx() {
   }

   public static void register() {
      UseEntityCallback.EVENT.register(yx::interact);
      ServerTickEvents.END_SERVER_TICK.register((EndTick)server -> tickPending(server, server.method_3780()));
      ServerLifecycleEvents.SERVER_STOPPED
         .register((ServerStopped)server -> PENDING.entrySet().removeIf(entry -> entry.getValue().girl().method_5682() == server));
   }

   private static void emit(class_3222 player, xY girl) {
      READY.put(girl, girl.field_6012 + 20);
      girl.method_37908()
         .method_43128(null, girl.method_23317(), girl.method_23318() + 2.1, girl.method_23321(), Hn.FRENNI_NOSE, class_3419.field_15254, 0.8F, 1.0F);
      int var2 = LAST_LINE.getOrDefault(girl, -1);
      int var3 = girl.method_6051().method_43048(var2 < 0 ? 5 : 4);
      if (var2 >= 0 && var3 >= var2) {
         var3++;
      }

      LAST_LINE.put(girl, var3);
      girl.triggerDynamicSmile();
      girl.triggerBlushFace(35);
      girl.sayTo(player, LINES[var3]);
   }

   private static yv trackedHead(xY girl) {
      class_243 var1 = null;
      class_1297 var2 = girl.getGazeEntityId() == 0 ? null : girl.method_37908().method_8469(girl.getGazeEntityId());
      if (var2 != null && var2.method_5805() && var2.method_5858(girl) < 1600.0) {
         var1 = var2.method_19538().method_1031(0.0, var2.method_5751() * 0.9, 0.0);
      }

      boolean var3 = girl.isAlwaysLookingAtOwner() || girl.isWatchingNearbyOwner();
      if (var1 == null && var3 && girl.method_35057() instanceof class_1657 var4 && var4.method_5805()) {
         var1 = var4.method_19538().method_1031(0.0, var4.method_5751() * 0.95, 0.0);
      }

      if (var1 == null && girl.getGazePoint().isPresent()) {
         class_243 var8 = class_243.method_24953((class_2382)girl.getGazePoint().get());
         if (var8.method_1025(girl.method_19538()) < 576.0) {
            var1 = var8;
         }
      }

      if (var1 != null && !girl.getFaceEmotion().ownsHead()) {
         class_243 var9 = var1.method_1020(girl.method_19538());
         float var10 = class_3532.method_15393((float)Math.toDegrees(Math.atan2(var9.field_1350, var9.field_1352)) - 90.0F - girl.field_6283);
         float var6 = (float)(-Math.toDegrees(Math.atan2(var1.field_1351 - girl.method_23320(), Math.max(0.1, var9.method_37267()))));
         float var7 = var3 ? 60.0F : 32.0F;
         return new yv(class_3532.method_15363(var10 * 0.85F, -var7, var7), class_3532.method_15363(var6 * 0.6F, -18.0F, 18.0F));
      } else {
         return new yv(0.0F, 0.0F);
      }
   }

   public static boolean serverHit(class_1657 player, xY girl) {
      yv var2 = trackedHead(girl);
      class_243 var3 = player.method_33571();
      class_243 var4 = poseCenter(girl.method_19538(), girl.field_6283, var2.yaw(), var2.pitch());
      double var5 = Math.toRadians(girl.field_6283 + var2.yaw());
      class_243 var7 = new class_243(-Math.sin(var5), 0.0, Math.cos(var5));
      if (var3.method_1020(var4).method_1026(var7) <= 0.05) {
         return false;
      } else {
         class_243 var8 = var3.method_1019(player.method_5828(1.0F).method_1021(4.5));
         Optional var9 = class_238.method_30048(var4, 0.22, 0.22, 0.22).method_992(var3, var8);
         if (var9.isEmpty()) {
            return false;
         } else {
            class_3965 var10 = girl.method_37908()
               .method_17742(new class_3959(var3, (class_243)var9.get(), class_3960.field_17558, class_242.field_1348, player));
            return var10.method_17783() == class_240.field_1333;
         }
      }
   }

   public static class_1269 interact(class_1657 player, class_1937 world, class_1268 hand, class_1297 entity, class_3966 hit) {
      if (entity instanceof xY var5 && hand == class_1268.field_5808) {
         yu var6 = new yu(player.method_5667(), var5.method_5667());
         if (!world.field_9236 && hit == null) {
            PENDING.remove(var6);
            return class_1269.field_5811;
         } else if (!eligible(player, var5) || hit == null || hit.method_17782() != var5) {
            return class_1269.field_5811;
         } else if (world.field_9236) {
            return clientHit.test(player, var5) ? class_1269.field_5812 : class_1269.field_5811;
         } else if (!serverHit(player, var5)) {
            return class_1269.field_5811;
         } else if (READY.getOrDefault(var5, Integer.MIN_VALUE) > var5.field_6012) {
            return class_1269.field_21466;
         } else {
            PENDING.putIfAbsent(var6, new yw(var5, world.method_8503().method_3780() + 2));
            return class_1269.field_21466;
         }
      } else {
         return class_1269.field_5811;
      }
   }

   static void tickPending(MinecraftServer server, int now) {
      Iterator var2 = PENDING.entrySet().iterator();

      while (var2.hasNext()) {
         Entry var3 = (Entry)var2.next();
         yw var4 = (yw)var3.getValue();
         xY var5 = var4.girl();
         if (var5.method_5682() == server && now >= var4.atTick()) {
            var2.remove();
            class_3222 var6 = server.method_3760().method_14602(((yu)var3.getKey()).player());
            if (var6 != null && eligible(var6, var5) && READY.getOrDefault(var5, Integer.MIN_VALUE) <= var5.field_6012) {
               emit(var6, var5);
            }
         }
      }
   }

   public static class_243 restCenter(xY girl) {
      return poseCenter(girl.method_19538(), girl.field_6283, 0.0F, 0.0F);
   }

   public static boolean eligible(class_1657 player, xY girl) {
      return "frenni".equals(girl.girlAssetId())
         && girl.method_5805()
         && !girl.method_31481()
         && girl.method_6181()
         && girl.method_6171(player)
         && player.method_5805()
         && !player.method_7325()
         && player.method_37908() == girl.method_37908()
         && player.method_5858(girl) <= 20.25
         && !girl.getStyle().geoName("frenni", girl.getStyleVariant()).startsWith("frenni_helldiver")
         && !girl.isPoweredOff()
         && !girl.isAwaitingBoot()
         && !girl.method_6113()
         && !girl.isDlcDormant()
         && !girl.isHeldStill()
         && !girl.isCarryingInArms()
         && !girl.hasRider()
         && !girl.method_24345()
         && !girl.method_6172()
         && !girl.isComplexAnimationPlaying()
         && !girl.inContactSequence()
         && !girl.isInNovelScene()
         && girl.method_5968() == null
         && girl.getWorkAnim() == 0
         && !Gn.active(girl)
         && !GW.active(girl);
   }

   public static void clientHitTest(BiPredicate<class_1657, xY> test) {
      clientHit = test;
   }

   public static class_243 poseCenter(class_243 origin, float bodyYaw, float headYaw, float headPitch) {
      double var4 = Math.toRadians(headPitch);
      double var6 = Math.toRadians(headYaw);
      double var8 = 2.3 * Math.cos(var4) - 3.8 * Math.sin(var4);
      double var10 = -2.3 * Math.sin(var4) - 3.8 * Math.cos(var4);
      double var12 = -var10 * Math.sin(var6);
      var10 *= Math.cos(var6);
      double var14 = Math.toRadians(2.5);
      double var16 = Math.toRadians(bodyYaw);
      double var18 = 22.0 + (11.0 + var8) * Math.cos(var14) + var10 * Math.sin(var14);
      double var20 = 2.0 - (11.0 + var8) * Math.sin(var14) + var10 * Math.cos(var14);
      return origin.method_1031(
         (-Math.cos(var16) * var12 + Math.sin(var16) * var20) / 16.0, var18 / 16.0, (-Math.sin(var16) * var12 - Math.cos(var16) * var20) / 16.0
      );
   }
}
